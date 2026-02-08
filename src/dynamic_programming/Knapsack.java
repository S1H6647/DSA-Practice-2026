package dynamic_programming;

public class Knapsack {

    static void main() {
        int bag = 8;
        int[] profit = {1, 2, 5, 6};
        int[] weight = {2, 3, 4, 5};
        int[][] dp = new int[profit.length + 1][bag + 1];

        int result = knapsack(profit, weight, dp);
        System.out.println(result);
    }

    static int knapsack(int[] profit, int[] weight, int[][] dp) {
        for (int i = 1; i < dp.length; i++) {
            for (int capacity = 1; capacity < dp[0].length; capacity++) {

                if (weight[i - 1] <= capacity) {
                    dp[i][capacity] = Math.max(
                            dp[i - 1][capacity],
                            profit[i - 1] + dp[i - 1][capacity - weight[i - 1]]
                    );

                } else {
                    dp[i][capacity] = dp[i - 1][capacity];
                }
            }
        }

        return dp[dp.length - 1][dp[0].length - 1];
    }
}
