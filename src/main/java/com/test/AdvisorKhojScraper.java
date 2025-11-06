package com.test;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CompletionService;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorCompletionService;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.function.BiFunction;
import java.util.stream.Collectors;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.math.NumberUtils;
import org.apache.commons.lang3.tuple.Pair;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.SneakyThrows;
import okhttp3.FormBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

public class AdvisorKhojScraper {
    private static final OkHttpClient client = new OkHttpClient.Builder().readTimeout(120, TimeUnit.SECONDS).connectTimeout(120, TimeUnit.SECONDS)
                                                                         .writeTimeout(120, TimeUnit.SECONDS).build();

    private static final Gson GSON = new Gson();

    @SneakyThrows
    public static void main(String[] args) {
        //        scrapePinAndCityData();

        List<List<String>> pinDetails = readPINDetails();
        int threadCount = 100;
        ExecutorService executorService = Executors.newFixedThreadPool(threadCount);
        int pinsPerThread = ((Double) Math.floor(pinDetails.size() / (double) threadCount)).intValue();
        int[] threadData = new int[threadCount + 1];
        Arrays.fill(threadData, pinsPerThread);
        threadData[0] = 0;
        Arrays.fill(threadData, 1, pinDetails.size() - (threadCount * pinsPerThread) + 1, pinsPerThread + 1);
        for (int i = 1, prefixSum = 0; i < threadData.length; ++i) {
            prefixSum += threadData[i];
            threadData[i] = prefixSum;
        }
        List<Pair<Integer, Integer>> startAndEnd = new ArrayList<>();

        for (int i = 0; i < threadCount; ++i) {
            startAndEnd.add(Pair.of(threadData[i], threadData[i + 1]));
        }

        List<Future> futures = new ArrayList<>();
        CompletionService<Void> cs = new ExecutorCompletionService<>(executorService);
        ConcurrentLinkedDeque<MFDData> mfdData = new ConcurrentLinkedDeque<>();
        for (Pair<Integer, Integer> sAndE : startAndEnd) {
            cs.submit(() -> {
                for (int i = sAndE.getLeft(); i < sAndE.getRight(); ++i) {
                    List<String> pinDetail = pinDetails.get(i);
                    String pin = pinDetail.get(4);
                    String region = pinDetail.get(3).replace("HQ", "").trim();
                    System.out.println(region + " " + pin);
                    List<MFDData> data = getMFDData(pin);
                    for (MFDData datum : data) {
                        datum.setCity(region);
                    }
                    mfdData.addAll(data);

                    if (mfdData.size() % 1000 == 0) {
                        System.out.println("Checkpoint " + mfdData.size());
                        Files.writeString(Path.of("/Users/laishramthoungamba/Desktop/advisor_khoj_mfd_data.csv"), mfdData.stream()
                                                                                                                         .map(datum -> String.format(
                                                                                                                                 "\"%s\",\"%s\","
                                                                                                                                         + "\"%s\","
                                                                                                                                         + "\"%s\","
                                                                                                                                         + "\"%s\","
                                                                                                                                         + "\"%s\","
                                                                                                                                         + "\"%s\","
                                                                                                                                         + "\"%s\","
                                                                                                                                         + "\"%s\"",
                                                                                                                                 datum.getName(),
                                                                                                                                 datum.getAddress(),
                                                                                                                                 datum.getEmail(),
                                                                                                                                 datum.getMobile(),
                                                                                                                                 datum.getCity(),
                                                                                                                                 datum.getArea(),
                                                                                                                                 datum.getExpertOn(),
                                                                                                                                 datum.getEducation(),
                                                                                                                                 datum.getExperience()))
                                                                                                                         .collect(Collectors.joining(
                                                                                                                                 "\n")),
                                          StandardCharsets.UTF_8);
                    }
                }
                return null;
            });
        }

        for (int i = 0; i < startAndEnd.size(); i++) {
            cs.take().get(5, TimeUnit.HOURS);
        }

        Files.writeString(Path.of("/Users/laishramthoungamba/Desktop/advisor_khoj_mfd_data.csv"), mfdData.stream().map(datum -> String.format(
                                                                                                                 "\"%s\",\"%s\",\"%s\",\"%s\"," +
                                                                                                                         "\"%s\",\"%s\",\"%s\"," +
                                                                                                                         "\"%s\",\"%s\"",
                                                                                                                 datum.getName(),
                                                                                                                 datum.getAddress(), datum.getEmail(),
                                                                                                                 datum.getMobile(), datum.getCity()
                                                                                                                 , datum.getArea(),
                                                                                                                 datum.getExpertOn(),
                                                                                                                 datum.getEducation(),
                                                                                                                 datum.getExperience()))
                                                                                                         .collect(Collectors.joining("\n")),
                          StandardCharsets.UTF_8);

        int i = 0;
    }

    private static List<MFDData> getMFDData(String pin) {
        System.out.println("\tgetting auto suggest for " + pin);
        List<String> areas = getAutoSuggestByPin2(pin);
        System.out.println("\tgetting auto suggest for " + pin + " DONE");
        return areas.stream().flatMap(area -> {
            System.out.println("\tgetting html for " + pin + " " + area);
            Document document = Jsoup.parse(getHtml(pin, area));
            System.out.println("\tgetting html for " + pin + " " + area + " DONE");
            return getMFDData(document, area).stream();
        }).collect(Collectors.toList());
    }

    private static List<MFDData> getMFDData(Document document, String area) {
        if (Objects.isNull(document)) {
            return new ArrayList<>();
        }
        if (Objects.isNull(document.getElementById("div_results"))) {
            return new ArrayList<>();
        }
        BiFunction<Element, String, String> getElementText = (element, className) -> element.getElementsByClass(className).stream().findFirst().map(
                Element::text).orElse(null);

        return document.getElementById("div_results").children().stream().map(element -> {
            String name = getElementText.apply(element, "advisor-name");
            String address = getElementText.apply(element, "advisor-address");
            String mobile = getElementText.apply(element, "advisor-mobile");
            String email = element.getElementsByTag("a").stream().map(e -> e.attr("href")).filter(href -> href.startsWith("mailto:")).findFirst().map(
                    x -> x.replace("mailto:", "")).orElse(null);
            String expertOn = element.getElementsByClass("experton").stream().flatMap(e -> e.getElementsByTag("li").stream()).map(Element::text)
                                     .collect(Collectors.joining(", "));
            String eduExp = element.getElementsByClass("advisor-eduexp").stream().findFirst().map(Element::text).orElse(null);
            String education = null;
            String experience = null;
            if (StringUtils.isNotBlank(eduExp)) {
                experience = eduExp.substring(eduExp.lastIndexOf("/") + 1).trim();
                education = eduExp.substring(0, eduExp.lastIndexOf("/")).trim();
            }
            return MFDData.builder().name(name).address(address).email(email).mobile(mobile).area(area).expertOn(expertOn).education(education)
                          .experience(experience).build();
        }).collect(Collectors.toList());
    }

    private static List<List<String>> readPINDetails() throws IOException {
        List<String> lines = Files.readAllLines(Path.of("/Users/laishramthoungamba/Desktop/city_pin_details.csv"));
        return lines.stream().skip(1).map(line -> Arrays.stream(line.split(",")).collect(Collectors.toList())).collect(Collectors.toList());
    }

    @SneakyThrows
    private static String getHtml(String pin, String area) {
        if (area.contains(" ")) {
            area = area.replace(" ", "-");
        }
        if (area.contains(";")) {
            area = area.replace(";", "");
        }
        String url = "https://www.advisorkhoj.com/" + area + "/Mutual-Fund-Advisor-%3Cnear%3E-Pin-Code-" + pin
                + "?distance=40&experience=1&sortby=Recommended";
        Request request = new Request.Builder().url(url).get().build();
        int retry = 10;
        do {
            try (Response response = client.newCall(request).execute()) {
                //                Response response = client.newCall(request).execute();
                //            response.close();
                return response.body().string();
            } catch (Exception e) {
                System.out.println("exception with pin " + pin + " area " + area);
                e.printStackTrace();
                Thread.sleep(1000 * 60 * 5);
                //                return "";
            }
        } while (retry-- >= 0);
        return "";
    }

    private static List<String> getAutoSuggestByPin2(String pin) {
        RequestBody requestBody = new FormBody.Builder().add("keyword", pin).build();
        Request request = new Request.Builder().url("https://www.advisorkhoj.com/autoSuggestPincodeCityAndArea").post(requestBody).build();
        int retry = 10;
        do {
            try (Response response = client.newCall(request).execute()) {
                //                Response response = client.newCall(request).execute();
                List<String> suggestions = GSON.fromJson(response.body().string(), new TypeToken<List<String>>() {}.getType());
                return suggestions.stream().filter(x -> x.contains(",")).map(x -> x.substring(x.indexOf(",") + 1).trim()).collect(
                        Collectors.toList());
            } catch (Exception e) {
                System.out.println("exception with auto-suggest pin " + pin);
                e.printStackTrace();
            }
        } while (retry-- >= 0);
        return new ArrayList<>();
    }

    private static void scrapePinAndCityData() throws IOException {
        List<String> lines = Files.readAllLines(Path.of("/Users/laishramthoungamba/Downloads/india pincode final.csv"));
        List<String> pins = lines.stream().skip(1).map(line -> line.split(",")[0]).filter(NumberUtils::isCreatable).toList();
        int threadCount = 100;
        ExecutorService executorService = Executors.newFixedThreadPool(threadCount);
        int pinsPerThread = ((Double) Math.floor(pins.size() / (double) threadCount)).intValue();
        int[] threadData = new int[threadCount + 1];
        Arrays.fill(threadData, pinsPerThread);
        threadData[0] = 0;
        Arrays.fill(threadData, 1, pins.size() - (threadCount * pinsPerThread) + 1, pinsPerThread + 1);
        for (int i = 1, prefixSum = 0; i < threadData.length; ++i) {
            prefixSum += threadData[i];
            threadData[i] = prefixSum;
        }
        List<Pair<Integer, Integer>> startAndEnd = new ArrayList<>();

        for (int i = 0; i < threadCount; ++i) {
            startAndEnd.add(Pair.of(threadData[i], threadData[i + 1]));
        }

        List<Future> futures = new ArrayList<>();
        ConcurrentHashMap<String, List<String>> cityByPin = new ConcurrentHashMap<>();
        for (Pair<Integer, Integer> sAndE : startAndEnd) {
            futures.add(executorService.submit(() -> {
                for (int pinIdx = sAndE.getLeft(); pinIdx < sAndE.getRight(); ++pinIdx) {
                    String pin = pins.get(pinIdx);
                    System.out.println(pin);
                    PincodeResponse response = getPODetails(pin).stream().findFirst().orElse(null);
                    PostOffice postOffice = response.getPostOffices().stream().findFirst().orElse(null);
                    cityByPin.put(pin,
                                  Arrays.asList(postOffice.getState(), postOffice.getDistrict(), postOffice.getDivision(), postOffice.getRegion(),
                                                postOffice.getPincode()));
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

        try (FileWriter fw = new FileWriter("/Users/laishramthoungamba/Desktop/city_pin_details.csv")) {
            fw.append("State,District,Division,Region,Pincode\n");
            for (List<String> value : cityByPin.values()) {
                fw.append(String.join(",", value) + "\n");
            }
        } catch (Exception ex) {
            throw ex;
        }

        int i = 0;
    }

    private static List<PincodeResponse> getPODetails(String pin) {
        Request request = new Request.Builder().url("https://api.postalpincode.in/pincode/" + pin).get().build();
        try {
            Response response = client.newCall(request).execute();
            return GSON.fromJson(response.body().string(), new TypeToken<List<PincodeResponse>>() {}.getType());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Getter
    @Builder
    private static class MFDData {
        private String name;

        private String address;

        private String email;

        private String mobile;

        @Setter
        private String city;

        private String area;

        private String expertOn;

        private String education;

        private String experience;
    }

    @Getter
    public class PincodeResponse {
        @SerializedName ("Message")
        private String message;

        @SerializedName ("Status")
        private String status;

        @SerializedName ("PostOffice")
        private List<PostOffice> postOffices;
    }

    @Getter
    class PostOffice {
        @SerializedName ("Name")
        private String name;

        @SerializedName ("Description")
        private String description;

        @SerializedName ("BranchType")
        private String branchType;

        @SerializedName ("DeliveryStatus")
        private String deliveryStatus;

        @SerializedName ("Circle")
        private String circle;

        @SerializedName ("District")
        private String district;

        @SerializedName ("Division")
        private String division;

        @SerializedName ("Region")
        private String region;

        @SerializedName ("Block")
        private String block;

        @SerializedName ("State")
        private String state;

        @SerializedName ("Country")
        private String country;

        @SerializedName ("Pincode")
        private String pincode;
    }
}
