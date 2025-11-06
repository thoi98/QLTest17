package com.test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Stack;
import java.util.stream.Collectors;
import com.hp.gagawa.java.elements.S;

public class AggressiveCows {
    public static void main(String[] args) {
        //        aggressiveCows(new int[] { 106, 113, 122, 0 }, 2);
        aggressiveCows(new int[] { 7, 13, 11 }, 3);
        StringBuilder s = new StringBuilder();
        List<String> words = new ArrayList<>();
        Collections.reverse(words);
        words.stream().collect(Collectors.joining(" "));
    }

    public static int aggressiveCows(int[] stalls, int k) {
        // code here
        Arrays.sort(stalls);
        int lo = 1;
        int hi = stalls[stalls.length - 1] - stalls[0];
        while (lo < hi) {
            int mid = (lo + hi) / 2;
            if (mid == lo) {
                ++mid;
            }
            System.out.println(lo + "," + hi + "->" + mid);
            if (isPossible(stalls, k, mid)) {
                lo = mid;
            } else {
                hi = mid - 1;
            }
        }
        return lo;
    }

    private static boolean isPossible(int[] stalls, int k, int minDist) {
        int last = -1;
        for (int i = 0; i < stalls.length && k > 0; ++i) {
            if (last < 0 || stalls[i] - last >= minDist) {
                --k;
                last = stalls[i];
            }
        }
        return k == 0;
    }
}
