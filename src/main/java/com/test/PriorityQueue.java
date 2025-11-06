package com.test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class PriorityQueue {
    public static void main(String[] args) {
        for (String x : generateParenthesis(4)) {
            System.out.println(x);
        }
    }

    public static List<String> generateBinaryStrings(int n) {
        if (n == 1) {
            return Arrays.asList("0", "1");
        }
        return Stream.of("0", "1").flatMap(x -> generateBinaryStrings(n - 1).stream().filter(y -> x.equals("0") || y.startsWith("0")).map(y -> x + y))
                     .toList();
    }

    private static Map<Integer, List<String>> memo = new HashMap<>();

    public static List<String> generateParenthesis(int n) {
        if (n == 1) {
            return new ArrayList<>(Collections.singletonList("()"));
        }
        List<String> ans = generateParenthesis(n - 1).stream().map(x -> "(" + x + ")").collect(Collectors.toList());

        for (int i = 1; i < n; ++i) {
            int finalI = i;
            int finalNI = n - i;
            ans.addAll(generateParenthesis(i).stream().flatMap(x -> generateParenthesis(finalNI).stream().map(y -> x + y))
                                             .collect(Collectors.toList()));
            ans.addAll(generateParenthesis(n - i).stream().flatMap(x -> generateParenthesis(finalI).stream().map(y -> x + y))
                                                 .collect(Collectors.toList()));
        }
        memo.put(n, ans);
        return ans;
    }

    public static class Node {
        int val;

        Node next;

        Node random;

        public Node(int data) {
            this.val = data;
        }
    }
}
