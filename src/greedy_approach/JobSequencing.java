package greedy_approach;

import java.util.Arrays;

public class JobSequencing {
    static void main() {
        int[] profit = {20, 15, 10, 5, 3};
        int[] deadlines = {2, 2, 1, 3, 3};

        int maxDeadline = findHighestDeadline(deadlines);

        sequenceJob(profit, deadlines, maxDeadline);
    }

    static int findHighestDeadline(int[] deadlines) {
        int highest = deadlines[0];

        for (int i = 1; i < deadlines.length; i++) {
            if (deadlines[i] > highest) {
                highest = deadlines[i];
            }
        }
        return highest;
    }

    static void sequenceJob(int[] profit, int[] deadlines, int maxDeadline) {
        int[] result = new int[maxDeadline];
        boolean[] slotFilled = new boolean[maxDeadline];
        int totalProfits = 0;

        for (int i = 0; i < profit.length; i++) {
            for (int j = Math.min(maxDeadline, deadlines[i]) - 1; j >= 0; j--) {
                if (!slotFilled[j]) {
                    slotFilled[j] = true;
                    result[j] = profit[i];
                    totalProfits += profit[i];
                    break;
                }
            }
        }

        System.out.println("Scheduled Profits: " + Arrays.toString(result));
        System.out.println("Total profits: " + totalProfits);
    }
}
