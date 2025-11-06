package com.test;

import com.google.common.math.DoubleMath;

public class ManachersAlgo {
    public static void main(String[] args) {
        int x = ((Double) Math.ceil(1 / 0.5)).intValue();
        String s = longestPalindrome("aaaa");
    }

    public int minSensors(int n, int m, int k) {
        double reach = 2.0 * k - 1;
        return ((Double) (Math.ceil(n / reach) * Math.ceil(m / reach))).intValue();
    }

    private static String longestPalindrome(String string) {
        String str = string.replaceAll("", "_");
        String palindrome = String.valueOf(str.charAt(1));
        int[] dp = new int[str.length()];

        int l = 0;
        int r = 0;
        for (int i = 1; i < str.length() - 1; ++i) {
            if (i < r) {
                dp[i] = Math.min(r - i, dp[l + r - i]);
            }
            int j = str.charAt(i) != '_' || dp[i] > 0 ? dp[i] + 2 : dp[i] + 1;
            for (; i - j > 0 && i + j < str.length() - 1 && str.charAt(i - j) == str.charAt(i + j); j += 2)
                ;
            dp[i] = Math.max(j - 2, 0);

            if (i + dp[i] > r) {
                l = i - dp[i];
                r = i + dp[i];
            }

            if (dp[i] + 1 > palindrome.length()) {
                palindrome = string.substring((i - dp[i]) / 2, (i + dp[i]) / 2 + 1);
            }
        }
        return palindrome;
    }
}
