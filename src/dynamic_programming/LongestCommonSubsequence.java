package dynamic_programming;

import java.util.Arrays;

public class LongestCommonSubsequence {
    static void main() {
        String string1 = "xyyxxy";
        String string2 = "xxyxxyy";

        int[][] dp = new int[string1.length() + 1][string2.length() + 1];

        int longestSubsequenceLength = findLongestCommonSubsequence(string1, string2, dp);
        System.out.println(longestSubsequenceLength);

        String subsequence = getLCSString(string1, string2, dp);
        System.out.println(subsequence);
    }

    static int findLongestCommonSubsequence(String s1, String s2, int[][] dp) {
        // Fills entire 1st row with 0
        Arrays.fill(dp[0], 0);

        // Fill col with 0
        for (int i = 0; i < dp.length; i++) {
            dp[i][0] = 0;
        }

        for (int i = 1; i < dp.length; i++) {
            for (int j = 1; j < dp[0].length; j++) {
                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    dp[i][j] = 1 + dp[i - 1][j - 1];
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }

        return dp[s1.length()][s2.length()];
    }

    static String getLCSString(String s1, String s2, int[][] dp) {
        StringBuilder sb = new StringBuilder();
        int i = s1.length();
        int j = s2.length();

        // Loop until we hit the 0th row or 0th column
        while (i > 0 && j > 0) {
            // If characters match, it's part of the LCS
            if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                sb.append(s1.charAt(i - 1));
                i--;
                j--;
            }
            // If not, move in the direction of the larger DP value
            else if (dp[i - 1][j] > dp[i][j - 1]) {
                i--;
            } else {
                j--;
            }
        }

        // Since we backtracked, the string is currently backwards
        return sb.reverse().toString();
    }
}
