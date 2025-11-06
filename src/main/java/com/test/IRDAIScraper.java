package com.test;

import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;
import org.apache.commons.lang3.math.NumberUtils;
import org.apache.commons.lang3.tuple.Pair;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.parser.Parser;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Lists;
import com.google.gson.Gson;
import lombok.Builder;
import lombok.Getter;
import lombok.SneakyThrows;
import okhttp3.FormBody;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

public class IRDAIScraper {
    private static final OkHttpClient client = new OkHttpClient.Builder().readTimeout(120, TimeUnit.SECONDS).connectTimeout(120, TimeUnit.SECONDS)
                                                                         .writeTimeout(120, TimeUnit.SECONDS).build();

    private static final Gson GSON = new Gson();

    @SneakyThrows
    public static void main(String[] args) {
        String[] insurerKeywordsByRank = new String[] { "Bajaj", "TATA", "Star", "HDFC", "ICICI" };
        String[] stateKeywordsByRank = new String[] { "Andhra", "Maharashtra", "Karnataka", "Haryana", "Telangana", "Tamil nadu", "Delhi" };
        String[] districtKeywordsByRank =
                new String[] { "Mumbai", "Pune", "Nagpur", "Nashik", "Thane", "Bangalore", "Mysore", "Mangalore", "Gurgaon", "Hyderabad", "Chennai",
                        "Coimbatore", "Madurai" };

        List<String> existingFilePaths = Files.walk(Path.of("/Users/laishramthoungamba/Desktop/IRDAI")).filter(Files::isRegularFile).filter(
                x -> !x.getFileName().toString().equalsIgnoreCase("All.csv")).map(Path::toString).filter(x -> x.endsWith(".csv")).toList();

        Map<String, Object> existingData = !existingFilePaths.isEmpty() ? (Map<String, Object>) ObjectUtil.get(group(existingFilePaths), ".Users"
                + ".laishramthoungamba.Desktop.IRDAI") : new HashMap<>();

        List<String> insuranceTypes = Arrays.asList("2", "3", "1");
        List<State> states = sortObjByKeyWordRankings(stateKeywordsByRank, getStates());
        ConcurrentLinkedDeque<Agent> agents = new ConcurrentLinkedDeque<>();
        List<Field> agentFields = Arrays.stream(Agent.class.getDeclaredFields()).toList();

        Path allDataFilePath = Path.of("/Users/laishramthoungamba/Desktop/IRDAI/All.csv");
        String header = agentFields.stream().map(Field::getName).collect(Collectors.joining(","));
        if (allDataFilePath.getParent() != null) {
            Files.createDirectories(allDataFilePath.getParent()); // creates parent dirs if missing
            Files.write(allDataFilePath, header.getBytes(StandardCharsets.UTF_8), StandardOpenOption.CREATE, StandardOpenOption.APPEND,
                        StandardOpenOption.WRITE);
        }

        int threadCount = 100;
        ExecutorService executorService = Executors.newFixedThreadPool(threadCount);
        for (String insuranceType : insuranceTypes) {
            List<Insurer> insurers = sortObjByKeyWordRankings(insurerKeywordsByRank, getInsurer(insuranceType));
            for (Insurer insurer : insurers) {
                for (State state : states) {
                    List<District> districts = sortObjByKeyWordRankings(districtKeywordsByRank, getDistrict(state.getId()));
                    for (District district : districts) {
                        String pinKey = String.format("%s.%s(%s,%s).%s(%s).%s(%s)", insuranceType, insurer.getName(), insurer.getInsuranceId(),
                                                      insurer.getUserId(), state.getName(), state.getId(), district.getName(), district.getId());
                        Set<Integer> existingPins = ((List<String>) ObjectUtil.getOrDefault(existingData, pinKey, new ArrayList<>())).stream().map(
                                x -> x.replace(".csv", "")).map(Integer::valueOf).collect(Collectors.toSet());

                        List<Integer> pins = new ArrayList<>();
                        for (int pin = NumberUtils.toInt(district.getPinRangeFrom()); pin <= NumberUtils.toInt(district.getPinRangeTo()); ++pin) {
                            if (existingPins.contains(pin)) {
                                continue;
                            }
                            pins.add(pin);
                        }

                        List<Integer>[] pinsPerThread = new List[threadCount];
                        int noPinsPerThread = pins.size() / threadCount;
                        int[] threadData = new int[threadCount];
                        Arrays.fill(threadData, noPinsPerThread);
                        Arrays.fill(threadData, 0, pins.size() % threadCount, noPinsPerThread + 1);

                        int pinIdx = 0;
                        for (int i = 0; i < threadCount; ++i) {
                            pinsPerThread[i] = new ArrayList<>();
                            for (int j = 0; j < threadData[i]; ++j) {
                                pinsPerThread[i].add(pins.get(pinIdx++));
                            }
                        }

                        List<Future> futures = new ArrayList<>();

                        System.out.println(insuranceType + " " + insurer.getName() + " " + state.getName() + " " + district.getName() + " pinCount("
                                                   + pins.size() + ")");
                        for (List<Integer> curThreadPins : pinsPerThread) {
                            futures.add(executorService.submit(() -> {
                                for (int pin : curThreadPins) {
                                    List<Agent> agentList = getAgents(insuranceType, insurer.getUserId(), state.getId(), district.getId(),
                                                                      String.valueOf(pin));
                                    System.out.println("\t\t" + pin + " -> " + agentList.size() + (agentList.size() > 0 ? "\t\t\tJackpot" : ""));
                                    //                                    agents.addAll(agentList);
                                    if (!agentList.isEmpty()) {
                                        System.out.println("\t\t\tfound " + agentList.size());
                                    }

                                    String csvData = agentList.stream().map(agent -> {
                                        //noinspection CodeBlock2Expr
                                        return agentFields.stream().map(f -> {
                                            try {
                                                return "\"" + f.get(agent) + "\"";
                                            } catch (IllegalAccessException e) {
                                                throw new RuntimeException(e);
                                            }
                                        }).collect(Collectors.joining(","));
                                    }).collect(Collectors.joining("\n"));

                                    Path filePath = Path.of(
                                            String.format("/Users/laishramthoungamba/Desktop/IRDAI/%s/%s(%s,%s)/%s(%s)/%s(%s)/%s.csv", insuranceType,
                                                          insurer.getName(), insurer.getInsuranceId(), insurer.getUserId(), state.getName(),
                                                          state.getId(), district.getName(), district.getId(), pin));

                                    try {
                                        if (filePath.getParent() != null) {
                                            Files.createDirectories(filePath.getParent()); // creates parent dirs if missing
                                        }
                                        Files.write(filePath, (header + "\n" + csvData).getBytes(StandardCharsets.UTF_8), StandardOpenOption.CREATE,
                                                    StandardOpenOption.TRUNCATE_EXISTING, StandardOpenOption.WRITE);
                                        if (!agentList.isEmpty()) {
                                            Files.write(allDataFilePath, ("\n" + csvData).getBytes(StandardCharsets.UTF_8), StandardOpenOption.CREATE,
                                                        StandardOpenOption.APPEND, StandardOpenOption.WRITE);
                                        }
                                    } catch (IOException e) {
                                        throw new RuntimeException(e);
                                    }
                                }
                            }));
                        }

                        for (Future future : futures) {
                            try {
                                future.get();
                            } catch (InterruptedException e) {
                                throw new RuntimeException(e);
                            } catch (ExecutionException e) {
                                throw new RuntimeException(e);
                            }
                        }

                    }
                }
            }
        }
        int x = 0;
    }

    private static List<State> getStates() {
        Request request = new Request.Builder().url("https://agencyportal.irdai.gov.in/_WebService/General/DataLoader.asmx/GetState").post(
                RequestBody.create(new byte[] {})).build();
        try {
            Response response = client.newCall(request).execute();
            Document document = Jsoup.parse(response.body().string(), "", Parser.xmlParser());

            return document.getElementsByTag("Table").stream().map(element -> {
                //noinspection CodeBlock2Expr
                return State.builder().id(element.getElementsByTag("SNo").get(0).text().trim()).name(element.getElementsByTag("varStateName").get(0)
                                                                                                            .text().trim()).build();
            }).collect(Collectors.toList());
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    private static List<District> getDistrict(String stateId) {
        Request request = new Request.Builder().url("https://agencyportal.irdai.gov.in/_WebService/General/DataLoader.asmx/GetDistrict").post(
                RequestBody.create(GSON.toJson(ImmutableMap.of("StateID", stateId)).getBytes(StandardCharsets.UTF_8),
                                   MediaType.get("application/json; charset=utf-8"))).build();
        try {
            Response response = client.newCall(request).execute();
            Document document = Jsoup.parse(response.body().string(), "", Parser.xmlParser());
            return document.getElementsByTag("Table").stream().map(element -> {
                String pinRange = element.getElementsByTag("varPINCodeRange").get(0).text().trim();
                String[] pinRangeSplit = pinRange.split("-");
                return District.builder().id(element.getElementsByTag("sntDistrictID").get(0).text().trim()).name(element.getElementsByTag(
                        "varDistrictName").get(0).text().trim()).pinRangeFrom(pinRangeSplit[0]).pinRangeTo(pinRangeSplit[1]).build();
            }).collect(Collectors.toList());
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    private static List<Insurer> getInsurer(String insuranceType) {
        Request request = new Request.Builder().url("https://agencyportal.irdai.gov.in/_WebService/General/DataLoader.asmx/GetInsurer").post(
                RequestBody.create(GSON.toJson(ImmutableMap.of("InsuranceType", insuranceType)).getBytes(StandardCharsets.UTF_8),
                                   MediaType.get("application/json; charset=utf-8"))).build();
        try {
            Response response = client.newCall(request).execute();
            Document document = Jsoup.parse(response.body().string(), "", Parser.xmlParser());
            return document.getElementsByTag("Table").stream().map(element -> {
                //noinspection CodeBlock2Expr
                return Insurer.builder().userId(element.getElementsByTag("intTblMstInsurerUserID").get(0).text().trim()).name(
                        element.getElementsByTag("varName").get(0).text().trim()).insuranceId(element.getElementsByTag("varInsurerID").get(0).text()
                                                                                                     .trim()).build();
            }).collect(Collectors.toList());
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    private static List<Agent> getAgents(String insuranceType, String insurerUserId, String stateId, String districtId, String pin) {
        List<Agent> agents = new ArrayList<>();
        int page = 0;
        while (true) {
            String query = String.format(",,,%s,%s,%s,%s,%s", insuranceType, insurerUserId, stateId, districtId, pin);
            RequestBody requestBody = new FormBody.Builder().add("page", String.valueOf(++page)).add("rp", "9999").add("sortname", "AgentName").add(
                    "sortorder", "asc").add("customquery", query).build();

            Request request = new Request.Builder().url("https://agencyportal.irdai.gov.in/_WebService/PublicAccess/AgentLocator.asmx/LocateAgent")
                                                   .post(requestBody).addHeader("Cookie", "ASP.NET_SessionId = ywb2wdkbd3o1d0ev353zizd2 ").build();
            List<Agent> pageAgents = new ArrayList<>();
            boolean retry = false;
            do {
                try {
                    Response response = client.newCall(request).execute();
                    Document document = Jsoup.parse(response.body().string(), "", Parser.xmlParser());
                    pageAgents = document.getElementsByTag("rows").get(0).getElementsByTag("row").stream().map(element -> {
                        //noinspection CodeBlock2Expr
                        List<Element> cells = element.getElementsByTag("cell");
                        return Agent.builder().id(cells.get(0).text().trim()).name(cells.get(1).text().trim()).licenseNo(cells.get(2).text().trim())
                                    .irdaURN(cells.get(3).text().trim()).agentId(cells.get(4).text().trim()).insuranceType(cells.get(5).text().trim())
                                    .insurerType(cells.get(6).text().trim()).dpId(cells.get(7).text().trim()).state(cells.get(8).text().trim())
                                    .district(cells.get(9).text().trim()).pin(cells.get(10).text().trim()).validFrom(cells.get(11).text().trim())
                                    .validTo(cells.get(12).text().trim()).absorbedAgent(cells.get(13).text().trim()).phoneNo(cells.get(14).text()
                                                                                                                                  .trim()).mobileNo(
                                        cells.get(15).text().trim()).build();
                    }).collect(Collectors.toList());
                    retry = false;

                    agents.addAll(pageAgents);
                } catch (IOException e) {
                    e.printStackTrace();
                    retry = true;
                }
            } while (retry);
            if (pageAgents.isEmpty()) {
                break;
            }
        }
        return agents;
    }

    private static Object group(List<String> filePaths) {
        if (filePaths.stream().noneMatch(x -> x.contains("/"))) {
            return filePaths;
        }
        Map<String, List<String>> grouped = filePaths.stream().collect(
                Collectors.toMap(x -> x.substring(0, x.indexOf("/")), x -> Lists.newArrayList(x.substring(x.indexOf("/") + 1)), (l1, l2) -> {
                    l1.addAll(l2);
                    return l1;
                }));
        return grouped.entrySet().stream().collect(Collectors.toMap(Map.Entry::getKey, x -> group(x.getValue())));
    }

    private static List<String> sortByKeyWordRankings(String[] keywordsByRank, List<String> data) {
        Map<String, Integer> keywordsByRankMap = new HashMap<>();
        for (int i = 0; i < keywordsByRank.length; ++i) {
            keywordsByRankMap.putIfAbsent(keywordsByRank[i].toLowerCase(), i);
        }

        //noinspection ComparatorCombinators
        return data.stream().map(datum -> {
            List<Integer> ranks = keywordsByRankMap.keySet().stream().filter(kw -> datum.toLowerCase().contains(kw)).map(keywordsByRankMap::get)
                                                   .toList();
            int rank = ranks.stream().min(Integer::compare).orElse(1000);
            int subRank = ranks.stream().reduce(0, Integer::sum);
            return Pair.of(datum, new int[] { rank, ranks.size(), subRank });
        }).sorted((a, b) -> {
            int rankComparison = Integer.compare(a.getValue()[0], b.getValue()[0]);
            if (rankComparison != 0) {
                return rankComparison;
            }
            rankComparison = Integer.compare(a.getValue()[1], b.getValue()[1]) * -1;
            if (rankComparison != 0) {
                return rankComparison;
            }
            return Integer.compare(a.getValue()[2], b.getValue()[2]);
        }).map(Pair::getKey).collect(Collectors.toList());
    }

    private static <T extends KeyWordSortable> List<T> sortObjByKeyWordRankings(String[] keywordsByRank, List<T> data) {
        Map<String, Integer> keywordsByRankMap = new HashMap<>();
        for (int i = 0; i < keywordsByRank.length; ++i) {
            keywordsByRankMap.putIfAbsent(keywordsByRank[i].toLowerCase(), i);
        }

        //noinspection ComparatorCombinators
        return data.stream().map(datum -> {
            List<Integer> ranks = keywordsByRankMap.keySet().stream().filter(kw -> datum.getSortBy().toLowerCase().contains(kw)).map(
                    keywordsByRankMap::get).toList();
            int rank = ranks.stream().min(Integer::compare).orElse(1000);
            int subRank = ranks.stream().reduce(0, Integer::sum);
            return Pair.of(datum, new int[] { rank, ranks.size(), subRank });
        }).sorted((a, b) -> {
            int rankComparison = Integer.compare(a.getValue()[0], b.getValue()[0]);
            if (rankComparison != 0) {
                return rankComparison;
            }
            rankComparison = Integer.compare(a.getValue()[1], b.getValue()[1]) * -1;
            if (rankComparison != 0) {
                return rankComparison;
            }
            return Integer.compare(a.getValue()[2], b.getValue()[2]);
        }).map(Pair::getKey).collect(Collectors.toList());
    }

    @Builder
    @Getter
    private static class State implements KeyWordSortable {
        private String name;

        private String id;

        @Override
        public String getSortBy() {
            return name;
        }
    }

    @Builder
    @Getter
    private static class District implements KeyWordSortable {
        private String name;

        private String id;

        private String pinRangeFrom;

        private String pinRangeTo;

        @Override
        public String getSortBy() {
            return name;
        }
    }

    @Builder
    @Getter
    private static class Insurer implements KeyWordSortable {
        private String name;

        private String userId;

        private String insuranceId;

        @Override
        public String getSortBy() {
            return name;
        }
    }

    @Builder
    @Getter
    private static class Agent {
        private String id;

        private String name;

        private String licenseNo;

        private String irdaURN;

        private String agentId;

        private String insuranceType;

        private String insurerType;

        private String dpId;

        private String state;

        private String district;

        private String pin;

        private String validFrom;

        private String validTo;

        private String absorbedAgent;

        private String phoneNo;

        private String mobileNo;
    }

    private static interface KeyWordSortable {
        String getSortBy();
    }
}
