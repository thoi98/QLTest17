package com.test;

import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLClassLoader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;
import org.antlr.v4.runtime.tree.TerminalNode;
import org.apache.commons.lang3.tuple.Pair;
import org.reflections.Reflections;
import org.reflections.scanners.Scanners;
import org.reflections.util.ConfigurationBuilder;
import com.google.common.collect.ImmutableMap;
import lombok.SneakyThrows;
import sun.misc.Unsafe;

public class SQLIndexSuggest {
    public static void main(String[] args) throws MalformedURLException, ClassNotFoundException {
        String targetClassesFilePath = "/Users/laishramthoungamba/IdeaProjects/LoanVista/narya/target/classes";
        String daoRootPckg = "in.loanvista.narya.persistence.dao";
        String baseDaoInterface = "in.loanvista.narya.persistence.dao.BaseDao";
        List<String> queries = loadSelectQueries(targetClassesFilePath, daoRootPckg, baseDaoInterface);

        List<String> insertQueries =
                loadInsertQueries(targetClassesFilePath, "in.loanvista.narya.persistence.model", "in.loanvista.narya.persistence.model.BaseModel");

        for (String query : insertQueries) {
            CharStream input = CharStreams.fromString(query);
            SQLLexer lexer = new SQLLexer(input);
            CommonTokenStream tokens = new CommonTokenStream(lexer);
            SQLParser parser = new SQLParser(tokens);

            ParseTree tree = parser.prog();

            SQLVisitor visitor = new SQLVisitor();
            Map<String, Object> queryData = (Map<String, Object>) visitor.visit(tree);
            queryData.put("query", query);
        }

        List<Map<String, Object>> indexes = new ArrayList<>();
        for (String query : queries) {
            CharStream input = CharStreams.fromString(query);
            SQLLexer lexer = new SQLLexer(input);
            CommonTokenStream tokens = new CommonTokenStream(lexer);
            SQLParser parser = new SQLParser(tokens);

            ParseTree tree = parser.prog();

            SQLVisitor visitor = new SQLVisitor();
            Map<String, Object> queryData = (Map<String, Object>) visitor.visit(tree);
            queryData.put("query", query);
            indexes.add(queryData);
        }

        Map<String, List<List<String>>> indexesByTable = indexes.stream().collect(
                Collectors.toMap(index -> (String) index.get("table"), index -> (List<List<String>>) index.get("indexes"), (l1, l2) -> {
                    l1.addAll(l2);
                    return l1.stream().distinct().collect(Collectors.toList());
                }));

        Map<String, List<List<String>>> existingIndexesByTable = new HashMap<>();
        try (Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/loanvista", "lv_dev", "dev")) {

            for (String table : indexesByTable.keySet()) {
                try {
                    existingIndexesByTable.put(table, new ArrayList<>());
                    ResultSet rs = c.prepareStatement("show create table " + table).executeQuery();
                    rs.next();
                    String[] lines = rs.getString(2).split("\n");
                    for (String line : lines) {
                        if (Stream.of("PRIMARY KEY", "UNIQUE KEY", "KEY").noneMatch(line.trim()::startsWith)) {
                            continue;
                        }
                        String[] cols = line.substring(line.indexOf("(") + 1, line.indexOf(")")).split(",");
                        List<String> columns = Arrays.stream(cols).map(col -> col.trim().substring(col.indexOf("`") + 1, col.lastIndexOf("`")))
                                                     .collect(Collectors.toList());
                        existingIndexesByTable.get(table).add(columns);
                    }
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        Map<String, List<List<String>>> missingIndexes = new HashMap<>();
        for (String table : indexesByTable.keySet()) {
            List<List<String>> data =
                    indexesByTable.get(table).stream().filter(i -> !existingIndexesByTable.get(table).contains(i)).collect(Collectors.toList());
            if (data.isEmpty()) {
                continue;
            }
            missingIndexes.put(table, data);
        }

        Map<String, List<String>> queriesToAddMissingIndicesByTable = missingIndexes.entrySet().stream().map(entry -> {
            String table = entry.getKey();
            List<String> queriesToAddIndices = entry.getValue().stream().map(cols -> {
                String indexName = table + "_" + String.join("_", cols);
                return String.format("ALTER TABLE %s ADD INDEX %s (%s);", table, indexName,
                        cols.stream().map(c -> "`" + c + "`").collect(Collectors.joining(",")));
            }).collect(Collectors.toList());
            return Pair.of(table, queriesToAddIndices);
        }).collect(Collectors.toMap(Pair::getKey, Pair::getValue));

        String queriesToAddMissingIndices1 = queriesToAddMissingIndicesByTable.entrySet().stream().map(entry -> {
            return "-- " + entry.getKey() + "\n" + String.join("\n", entry.getValue());
        }).collect(Collectors.joining("\n\n"));

        String queriesToAddMissingIndices2 =
                queriesToAddMissingIndicesByTable.values().stream().flatMap(List::stream).collect(Collectors.joining("\n"));
        System.out.println(queriesToAddMissingIndices1);
    }

    private static List<String> loadSelectQueries(String targetClassesFilePath, String daoRootPckg, String baseDaoInterface)
            throws MalformedURLException, ClassNotFoundException {
        File classesDir = new File(targetClassesFilePath);
        URL classesUrl = classesDir.toURI().toURL();
        URLClassLoader loader = new URLClassLoader(new URL[] { classesUrl }, Thread.currentThread().getContextClassLoader());

        ConfigurationBuilder cfg = new ConfigurationBuilder().addUrls(classesUrl).addClassLoaders(loader).setScanners(Scanners.SubTypes)
                                                             .filterInputsBy(path -> path != null && path.startsWith(daoRootPckg.replace('.', '/')));
        Reflections reflections = new Reflections(cfg);

        Class<?> baseDaoClass = loader.loadClass(baseDaoInterface);
        return reflections.getSubTypesOf(baseDaoClass).stream().flatMap(clazz -> Arrays.stream(clazz.getDeclaredFields()))
                          .filter(field -> field.getType() == String.class && Modifier.isFinal(field.getModifiers()) && Modifier.isStatic(
                                  field.getModifiers())).map(field -> {
                    field.setAccessible(true);
                    try {
                        return (String) field.get(null);
                    } catch (IllegalAccessException e) {
                        throw new RuntimeException(e);
                    }
                }).collect(Collectors.toList());
    }

    @SneakyThrows
    private static List<String> loadInsertQueries(String targetClassesFilePath, String modelRootPckg, String baseModel)
            throws MalformedURLException, ClassNotFoundException {
        File classesDir = new File(targetClassesFilePath);
        URL classesUrl = classesDir.toURI().toURL();
        URLClassLoader loader = new URLClassLoader(new URL[] { classesUrl }, Thread.currentThread().getContextClassLoader());

        ConfigurationBuilder cfg = new ConfigurationBuilder().addUrls(classesUrl).addClassLoaders(loader).setScanners(Scanners.SubTypes)
                                                             .filterInputsBy(
                                                                     path -> path != null && path.startsWith(modelRootPckg.replace('.', '/')));
        Reflections reflections = new Reflections(cfg);

        Class<?> baseModelClass = loader.loadClass(baseModel);

        Field f = Unsafe.class.getDeclaredField("theUnsafe");
        f.setAccessible(true);
        Unsafe unsafe = (Unsafe) f.get(null);
        return reflections.getSubTypesOf(baseModelClass).stream()
                          .flatMap(clazz -> Arrays.stream(clazz.getDeclaredMethods()).filter(m -> m.getName().equals("getInsertQuery")).map(m -> {
                              try {
                                  Object object = unsafe.allocateInstance(clazz);
                                  return (String) m.invoke(object);
                              } catch (Exception e) {
                                  throw new RuntimeException(e);
                              }
                          })).toList();
    }

    public static class SQLVisitor extends SQLBaseVisitor<Object> {
        @Override
        public Object visitInsert(SQLParser.InsertContext ctx) {
            String table = ctx.getChild(2).getText();
            String[] columns = ctx.getChild(com.test.SQLParser.ColumnsContext.class, 0).getText().split(",");

            SQLParser.CommaSeparatedParamsContext commaSeparatedParams = ctx.getChild(SQLParser.CommaSeparatedParamsContext.class, 0);

            Map<String, String> columnMap = new HashMap<>();
            for (int i = 0, j = 0; i < commaSeparatedParams.getChildCount(); ++i) {
                ParseTree child = commaSeparatedParams.getChild(i);
                if (child instanceof TerminalNode) {
                    continue;
                }
                columnMap.put(columns[j++], child.getChild(1).getText());
            }
            return ImmutableMap.of("table", table, "columnMap", columnMap);
        }

        @Override
        public Object visitSelect(com.test.SQLParser.SelectContext ctx) {
            String table = ctx.getChild(3).getText();

            List<List<String>> indexes = new ArrayList<>();
            Optional.ofNullable(ctx.getChild(com.test.SQLParser.WhereClauseContext.class, 0)).map(this::visit).map(x -> (List<List<String>>) x)
                    .map(indexes::addAll);

            List<String> orderByCols =
                    Optional.ofNullable(ctx.getChild(com.test.SQLParser.OrderByClauseContext.class, 0)).map(this::visit).map(x -> (List<String>) x)
                            .orElse(new ArrayList<>());
            indexes.forEach(i -> i.addAll(orderByCols));

            indexes = indexes.stream().map(i -> i.stream().distinct().collect(Collectors.toList())).distinct().collect(Collectors.toList());

            return new HashMap<>(ImmutableMap.of("table", table, "indexes", indexes));
        }

        @Override
        public Object visitWhereClause(com.test.SQLParser.WhereClauseContext ctx) {
            return visitChildren(ctx);
        }

        @Override
        public Object visitColumnConditions(com.test.SQLParser.ColumnConditionsContext ctx) {
            List<List<String>> indexes = new ArrayList<>();
            for (int i = 0; i < ctx.getChildCount(); ++i) {
                if (ctx.getChild(i) instanceof TerminalNode) {
                    continue;
                }
                List<List<String>> nestedConditions = (List<List<String>>) visit(ctx.getChild(i));

                List<List<String>> finalIndexes = indexes;
                indexes = indexes.isEmpty() ? nestedConditions : nestedConditions.stream().flatMap(condition -> finalIndexes.stream().map(l -> {
                    List<String> copy = new ArrayList<>();
                    copy.addAll(l);
                    return copy;
                }).peek(idx -> idx.addAll(condition))).collect(Collectors.toList());

            }
            if (ctx.getChild(0) instanceof com.test.SQLParser.IsNullOpContext) {
                indexes.add(new ArrayList<>());
            }
            //            return indexes.stream().filter(x -> !x.isEmpty()).collect(Collectors.toList());
            return indexes;
        }

        @Override
        public Object visitInOp(com.test.SQLParser.InOpContext ctx) {
            return new ArrayList<>(Collections.singletonList(new ArrayList<>(Collections.singletonList(ctx.getChild(0).getText()))));
        }

        @Override
        public Object visitNotInOp(SQLParser.NotInOpContext ctx) {
            return new ArrayList<>(Collections.singletonList(new ArrayList<>(Collections.singletonList(ctx.getChild(0).getText()))));
        }

        @Override
        public Object visitComparisonOp(com.test.SQLParser.ComparisonOpContext ctx) {
            return new ArrayList<>(Collections.singletonList(new ArrayList<>(Collections.singletonList(ctx.getChild(0).getText()))));
        }

        @Override
        public Object visitIsNullOp(com.test.SQLParser.IsNullOpContext ctx) {
            return new ArrayList<>(Collections.singletonList(new ArrayList<>()));
        }

        @Override
        public Object visitOrderByClause(com.test.SQLParser.OrderByClauseContext ctx) {
            List<String> index = new ArrayList<>();
            for (int i = 0; i < ctx.getChildCount(); ++i) {
                if (!(ctx.getChild(i) instanceof com.test.SQLParser.ColOrderByContext)) {
                    continue;
                }
                index.add((String) visit(ctx.getChild(i)));
            }
            return index;
        }

        @Override
        public Object visitColOrderBy(com.test.SQLParser.ColOrderByContext ctx) {
            return ctx.getChild(0).getText();
        }
    }
}