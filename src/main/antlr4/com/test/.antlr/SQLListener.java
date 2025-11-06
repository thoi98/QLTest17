// Generated from /Users/laishramthoungamba/IdeaProjects/test17/src/main/antlr4/com/test/SQL.g4 by ANTLR 4.13.1
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link SQLParser}.
 */
public interface SQLListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link SQLParser#prog}.
	 * @param ctx the parse tree
	 */
	void enterProg(SQLParser.ProgContext ctx);
	/**
	 * Exit a parse tree produced by {@link SQLParser#prog}.
	 * @param ctx the parse tree
	 */
	void exitProg(SQLParser.ProgContext ctx);
	/**
	 * Enter a parse tree produced by the {@code selectQuery}
	 * labeled alternative in {@link SQLParser#query}.
	 * @param ctx the parse tree
	 */
	void enterSelectQuery(SQLParser.SelectQueryContext ctx);
	/**
	 * Exit a parse tree produced by the {@code selectQuery}
	 * labeled alternative in {@link SQLParser#query}.
	 * @param ctx the parse tree
	 */
	void exitSelectQuery(SQLParser.SelectQueryContext ctx);
	/**
	 * Enter a parse tree produced by {@link SQLParser#select}.
	 * @param ctx the parse tree
	 */
	void enterSelect(SQLParser.SelectContext ctx);
	/**
	 * Exit a parse tree produced by {@link SQLParser#select}.
	 * @param ctx the parse tree
	 */
	void exitSelect(SQLParser.SelectContext ctx);
	/**
	 * Enter a parse tree produced by {@link SQLParser#whereClause}.
	 * @param ctx the parse tree
	 */
	void enterWhereClause(SQLParser.WhereClauseContext ctx);
	/**
	 * Exit a parse tree produced by {@link SQLParser#whereClause}.
	 * @param ctx the parse tree
	 */
	void exitWhereClause(SQLParser.WhereClauseContext ctx);
	/**
	 * Enter a parse tree produced by {@link SQLParser#orderByClause}.
	 * @param ctx the parse tree
	 */
	void enterOrderByClause(SQLParser.OrderByClauseContext ctx);
	/**
	 * Exit a parse tree produced by {@link SQLParser#orderByClause}.
	 * @param ctx the parse tree
	 */
	void exitOrderByClause(SQLParser.OrderByClauseContext ctx);
	/**
	 * Enter a parse tree produced by {@link SQLParser#colOrderBy}.
	 * @param ctx the parse tree
	 */
	void enterColOrderBy(SQLParser.ColOrderByContext ctx);
	/**
	 * Exit a parse tree produced by {@link SQLParser#colOrderBy}.
	 * @param ctx the parse tree
	 */
	void exitColOrderBy(SQLParser.ColOrderByContext ctx);
	/**
	 * Enter a parse tree produced by {@link SQLParser#limitClause}.
	 * @param ctx the parse tree
	 */
	void enterLimitClause(SQLParser.LimitClauseContext ctx);
	/**
	 * Exit a parse tree produced by {@link SQLParser#limitClause}.
	 * @param ctx the parse tree
	 */
	void exitLimitClause(SQLParser.LimitClauseContext ctx);
	/**
	 * Enter a parse tree produced by {@link SQLParser#columnConditions}.
	 * @param ctx the parse tree
	 */
	void enterColumnConditions(SQLParser.ColumnConditionsContext ctx);
	/**
	 * Exit a parse tree produced by {@link SQLParser#columnConditions}.
	 * @param ctx the parse tree
	 */
	void exitColumnConditions(SQLParser.ColumnConditionsContext ctx);
	/**
	 * Enter a parse tree produced by the {@code comparisonOp}
	 * labeled alternative in {@link SQLParser#columnEquation}.
	 * @param ctx the parse tree
	 */
	void enterComparisonOp(SQLParser.ComparisonOpContext ctx);
	/**
	 * Exit a parse tree produced by the {@code comparisonOp}
	 * labeled alternative in {@link SQLParser#columnEquation}.
	 * @param ctx the parse tree
	 */
	void exitComparisonOp(SQLParser.ComparisonOpContext ctx);
	/**
	 * Enter a parse tree produced by the {@code inOp}
	 * labeled alternative in {@link SQLParser#columnEquation}.
	 * @param ctx the parse tree
	 */
	void enterInOp(SQLParser.InOpContext ctx);
	/**
	 * Exit a parse tree produced by the {@code inOp}
	 * labeled alternative in {@link SQLParser#columnEquation}.
	 * @param ctx the parse tree
	 */
	void exitInOp(SQLParser.InOpContext ctx);
	/**
	 * Enter a parse tree produced by the {@code notInOp}
	 * labeled alternative in {@link SQLParser#columnEquation}.
	 * @param ctx the parse tree
	 */
	void enterNotInOp(SQLParser.NotInOpContext ctx);
	/**
	 * Exit a parse tree produced by the {@code notInOp}
	 * labeled alternative in {@link SQLParser#columnEquation}.
	 * @param ctx the parse tree
	 */
	void exitNotInOp(SQLParser.NotInOpContext ctx);
	/**
	 * Enter a parse tree produced by the {@code isNullOp}
	 * labeled alternative in {@link SQLParser#columnEquation}.
	 * @param ctx the parse tree
	 */
	void enterIsNullOp(SQLParser.IsNullOpContext ctx);
	/**
	 * Exit a parse tree produced by the {@code isNullOp}
	 * labeled alternative in {@link SQLParser#columnEquation}.
	 * @param ctx the parse tree
	 */
	void exitIsNullOp(SQLParser.IsNullOpContext ctx);
	/**
	 * Enter a parse tree produced by the {@code isNotNullOp}
	 * labeled alternative in {@link SQLParser#columnEquation}.
	 * @param ctx the parse tree
	 */
	void enterIsNotNullOp(SQLParser.IsNotNullOpContext ctx);
	/**
	 * Exit a parse tree produced by the {@code isNotNullOp}
	 * labeled alternative in {@link SQLParser#columnEquation}.
	 * @param ctx the parse tree
	 */
	void exitIsNotNullOp(SQLParser.IsNotNullOpContext ctx);
	/**
	 * Enter a parse tree produced by {@link SQLParser#columns}.
	 * @param ctx the parse tree
	 */
	void enterColumns(SQLParser.ColumnsContext ctx);
	/**
	 * Exit a parse tree produced by {@link SQLParser#columns}.
	 * @param ctx the parse tree
	 */
	void exitColumns(SQLParser.ColumnsContext ctx);
}