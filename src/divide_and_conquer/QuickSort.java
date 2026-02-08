package divide_and_conquer;

import java.util.Random;

public class QuickSort {
    int size = 9;
    int[] a;
    int pivot;

    QuickSort(int[] data) {
//        a = new int[size];
        a = data;
    }

    static void main() {
        int[] array = new int[]{10, 16, 8, 12, 15, 6, 3, 9, 5};
        QuickSort sort = new QuickSort(array);
        sort.quickSort(sort.a, 0, sort.a.length - 1);

        for (int i = 0; i < sort.a.length; i++) {
            System.out.print(sort.a[i] + " ");
        }
    }

    int generateRandomIndex(int[] a, int start, int end) {
        Random rand = new Random();
        return rand.nextInt(end - start + 1);
    }

    int partition(int[] a, int start, int end) {
        pivot = generateRandomIndex(a, start, end);
        int i = start;
        int j = end;

        while (i < j) {
            while (i <= end && a[i] <= a[pivot]) {
                i++;
            }
            while (a[j] > a[pivot]) {
                j--;
            }

            if (i < j) {
                swap(a, i, j);
            }
        }
        swap(a, pivot, j);
        return j;
    }

    void quickSort(int[] a, int start, int end) {
        if (start < end) {
            int p = partition(a, start, end);
            quickSort(a, start, p - 1);
            quickSort(a, p + 1, end);
        }
    }

    void swap(int[] a, int i, int j) {
        int temp = a[i];
        a[i] = a[j];
        a[j] = temp;
    }
}
