package greedy_approach;

public class Knapsack {
    public static void main(String[] args) {
        int capacity = 15;
        double[] profit = {10, 5, 15, 7, 6, 18, 3};
        double[] weight = {2, 3, 5, 7, 1, 4, 1};

        // Sort arrays based on ratio (profit/weight)
        sortArrays(profit, weight);

        // Now greedyChoice will work because the arrays are in the right order
        System.out.println("Max Profit: " + greedyChoice(weight, profit, capacity));
    }

    static void sortArrays(double[] profit, double[] weight) {
        int n = profit.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                double ratio1 = profit[j] / weight[j];
                double ratio2 = profit[j + 1] / weight[j + 1];

                // If the next ratio is higher, swap everything (Descending Sort)
                if (ratio1 < ratio2) {
                    // Swap Profit
                    double tempProfit = profit[j];
                    profit[j] = profit[j + 1];
                    profit[j + 1] = tempProfit;

                    // Swap Weight
                    double tempWeight = weight[j];
                    weight[j] = weight[j + 1];
                    weight[j + 1] = tempWeight;
                }
            }
        }
    }

    static double greedyChoice(double[] weight, double[] profit, int capacity) {
        double sum = 0;
        for (int i = 0; i < profit.length; i++) {
            if (weight[i] <= capacity) { // Changed < to <= to handle exact weights
                sum += profit[i];
                capacity -= (int) weight[i];
            } else {
                // Corrected fractional logic: Ratio * remaining capacity
                sum += ((profit[i] / weight[i]) * capacity);
                break;
            }
        }
        return sum;
    }


}
