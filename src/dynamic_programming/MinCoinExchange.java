package dynamic_programming;

import java.util.Arrays;

public class MinCoinExchange {
    static void main() {
        int[] coins = {1, 3, 4};
        int target = 6;
        int result = exchange(coins, target);
        System.out.println("Minimum coins needed: " + (result > target ? "Impossible" : result));
    }

    static int exchange(int[] coins, int target) {
        int max = target + 1;
        int[] dp = new int[max];
        Arrays.fill(dp, max);

        dp[0] = 0;

        for (int coin : coins) {
            for (int j = coin; j <= target; j++) {
                dp[j] = Math.min(dp[j], dp[j - coin] + 1);
            }
        }

        return dp[target];
    }
}
