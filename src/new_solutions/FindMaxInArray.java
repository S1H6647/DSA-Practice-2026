package new_solutions;

public class FindMaxInArray {
    static void main() {
        int[] arr = new int[]{4, 15, 8, 90, 12, 33, 1, 42};

        int max = findMax(arr, 0, arr.length - 1);

        System.out.println(max);
    }

    static int findMax(int[] arr, int start, int end) {
        if (start == end) {
            return arr[start];
        }

        if (end == start + 1) {
            return Math.max(arr[start], arr[end]);
        }

        int mid = start + (end - start) / 2;
        int leftMax = findMax(arr, start, mid);
        int rightMax = findMax(arr, mid + 1, end);
        return Math.max(leftMax, rightMax);
    }
}
