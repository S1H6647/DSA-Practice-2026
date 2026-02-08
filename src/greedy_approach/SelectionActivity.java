package greedy_approach;

public class SelectionActivity {
    static void main() {
        int[] start = {0, 8, 1, 5, 3, 5};
        int[] finish = {6, 9, 2, 9, 4, 7};

        sortActivities(start, finish);

        selectActivity(start, finish);
    }

    static void sortActivities(int[] start, int[] finish) {
        int n = finish.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                // Check if the current finish time is greater than the next
                if (finish[j] > finish[j + 1]) {

                    // Swap finish times
                    int tempFinish = finish[j];
                    finish[j] = finish[j + 1];
                    finish[j + 1] = tempFinish;

                    // Swap start times to keep them synchronized
                    int tempStart = start[j];
                    start[j] = start[j + 1];
                    start[j + 1] = tempStart;
                }
            }
        }
    }

    static void selectActivity(int[] start, int[] finish) {
        int j = 0;
        System.out.print(j + " ");

        for (int i = 1; i < start.length; i++) {
            if (start[i] >= finish[j]) {
                j = i;
                System.out.print(j + " ");
            }
        }
    }
}
