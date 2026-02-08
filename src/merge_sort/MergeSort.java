package merge_sort;

import java.util.Arrays;

public class MergeSort {

    static void main() {
        int[] a = {21, 16, 9, 13};
        MergeSort m = new MergeSort();
        m.mergeSort(a, 0, a.length - 1);

        System.out.println(Arrays.toString(a));
    }

    void mergeSort(int[] a, int start, int end) {
        if (start < end) {
            int mid = (start + end) / 2;
            mergeSort(a, start, mid);
            mergeSort(a, mid + 1, end);
            merge(a, start, mid, end);
        }
    }

    void merge(int[] a, int start, int mid, int end) {
        int[] temp = new int[end - start + 1];
        int i = start;
        int j = mid + 1;
        int k = 0;

        while (i <= mid && j <= end) {
            if (a[i] < a[j]) {
                temp[k++] = a[i++];
            } else {
                temp[k++] = a[j++];
            }
        }


        while (i <= mid) {
            temp[k++] = a[i++];
        }

        while (j <= end) {
            temp[k++] = a[j++];
        }

        for (int l = 0; l < temp.length; l++) {
            a[l + start] = temp[l];
        }
    }
}
