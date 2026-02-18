package divide_and_conquer;

// 1. Find max and min in the given array
public class Array {
    int[] arr = new int[]{10, 16, 8, 12, 15, 6, 3, 9, 5};

    static void main() {
        Array a = new Array();
        int max = a.findMax(a.arr, 0, a.arr.length - 1);
        System.out.println("Max: " + max);
    }

    int findMax(int[] arr, int start, int end) {
        if (start == end) {
            return arr[start];
        }

        if (end == start + 1) {
            return Math.max(arr[end], arr[start]);
        }
        int mid = (start + end) / 2;

        int leftMax = findMax(arr, start, mid);
        int rightMax = findMax(arr, mid + 1, end);

        return Math.max(leftMax, rightMax);
    }

    int findMax2(int[] arr) {
        int max = arr[0];
        for (int j : arr) {
            if (j > max) {
                max = j;
            }
        }
        return max;
    }
}
