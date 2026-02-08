package dynamic_programming;

import java.util.Arrays;

public class Fibonacci {

    static void main(String[] args) {
        int n = 4;
        int[] dp = new int[n + 1];

        Arrays.fill(dp, -1);

        System.out.println(findFibonacci(n, dp));
    }


    static int findFibonacci(int n, int[] dp) {
        if (n == 0 || n == 1) {
            return n;
        }
        if (dp[n] != -1) {
            return dp[n];
        }
        dp[n] = findFibonacci(n - 1, dp) + findFibonacci(n - 2, dp);
        return dp[n];
    }
}
