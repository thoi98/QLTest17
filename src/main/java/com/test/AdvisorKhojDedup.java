package com.test;

import java.io.FileReader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import com.opencsv.CSVReader;
import lombok.SneakyThrows;

public class AdvisorKhojDedup {
    @SneakyThrows
    public static void main(String[] args) {
        List<String> pinCodes = Files.readAllLines(Path.of("/Users/laishramthoungamba/Downloads/Untitled.txt"));
        List<String[]> allRows = new CSVReader(new FileReader("/Users/laishramthoungamba/Desktop/advisor_khoj_mfd_dedup_data.csv")).readAll();
        List<String> collectedPINs = allRows.stream().flatMap(x -> Arrays.stream(x[1].split("\\|"))).map(x -> x.substring(x.lastIndexOf("-") + 1))
                                            .map(String::trim).collect(Collectors.toList());

        Map<String, String[]> dedupData = allRows.stream().skip(1).filter(r -> !r[3].trim().equalsIgnoreCase("null")).collect(
                Collectors.toMap(r -> r[3].trim(), Function.identity(), (r1, r2) -> {
                    String[] row = new String[9];
                    try {
                        row[0] = Stream.of(r1[0], r2[0]).map(String::trim).distinct().collect(Collectors.joining(" | "));
                        row[1] = Stream.of(r1[1], r2[1]).map(String::trim).distinct().collect(Collectors.joining(" | "));
                        row[2] = Stream.of(r1[2], r2[2]).map(String::trim).distinct().collect(Collectors.joining(" | "));
                        row[3] = Stream.of(r1[3], r2[3]).map(String::trim).distinct().collect(Collectors.joining(" | "));
                        row[4] = Stream.of(r1[4], r2[4]).map(String::trim).distinct().collect(Collectors.joining(" | "));
                        row[5] = Stream.of(r1[5], r2[5]).map(String::trim).distinct().collect(Collectors.joining(" | "));
                        row[6] = Stream.of(r1[6], r2[6]).map(String::trim).distinct().collect(Collectors.joining(" | "));
                        row[7] = Stream.of(r1[7], r2[7]).map(String::trim).distinct().collect(Collectors.joining(" | "));
                        row[8] = Stream.of(r1[8], r2[8]).map(String::trim).distinct().collect(Collectors.joining(" | "));
                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }
                    return row;
                }));

        String stringData = dedupData.values().stream().map(row -> Arrays.stream(row).map(cell -> String.format("\"%s\"", cell))
                                                                         .collect(Collectors.joining(","))).collect(Collectors.joining("\n"));

        Files.writeString(Path.of("/Users/laishramthoungamba/Desktop/advisor_khoj_mfd_dedup_data.csv"), stringData);
        int x = 0;
    }
}
