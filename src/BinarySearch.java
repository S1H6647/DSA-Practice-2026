static int binarySearch(int[] a, int x) {
    int low = 0;
    int high = a.length - 1;

    while (low < high) {
        int mid = low + (high - low) / 2;

        if (a[mid] == x)
            return mid;
        else if (a[mid] < x)
            low = mid + 1;
        else high = mid - 1;
    }
    return -1;
}

void main() {
    int[] a = new int[]{1, 2, 3, 4, 5, 6, 7, 8};
    int res = binarySearch(a, 6);
    System.out.println(res);
}
