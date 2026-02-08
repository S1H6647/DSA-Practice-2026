package merge_sort;

import java.util.Arrays;

public class TwoWayMergeSortMultiArray {
    static int[] a = {2, 6, 9, 13};
    static int[] b = {1, 8, 11, 16};
    static int[] c = {3, 5, 10, 14};
    static int[] d = {4, 7, 12, 15};

    static int[] merge(int[] a, int[] b) {
        int[] c = new int[(a.length + b.length)];
        int i = 0, j = 0, k = 0;

        while (i < a.length && j < b.length) {
            if (a[i] > b[j]) {
                c[k++] = b[j++];
            } else {
                c[k++] = a[i++];
            }
        }

        while (i < a.length) {
            c[k++] = a[i++];
        }

        while (j < b.length) {
            c[k++] = b[j++];
        }

        return c;
    }

    static void main() {
        int[] newA = merge(a, b);
        int[] newB = merge(c, d);

        System.out.println(Arrays.toString(merge(newA, newB)));
    }
}
