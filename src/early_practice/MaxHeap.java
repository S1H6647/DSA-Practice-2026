package early_practice;

public class MaxHeap {
    int[] a = new int[7];
    int n = -1;

    public static void main(String[] args) {
        MaxHeap heap = new MaxHeap();

        heap.createMaxHeap(10);
        heap.createMaxHeap(20);
        heap.createMaxHeap(5);
        heap.createMaxHeap(30);
        heap.createMaxHeap(15);
        heap.createMaxHeap(18);
        heap.createMaxHeap(11);

        // Print heap array
        for (int i = 0; i <= heap.n; i++) {
            System.out.print(heap.a[i] + " ");
        }

        System.out.println();
        System.out.println("Max value: " + heap.deleteMax());

        for (int i = 0; i <= heap.n; i++) {
            System.out.print(heap.a[i] + " ");
        }
    }

    void createMaxHeap(int data) {
        n++;
        a[n] = data;
        int i = n;
        while (i > 0) {
            int parent = (i - 1) / 2;
            if (a[parent] < a[i]) {
                swap(a, parent, i);
                i = parent;
            } else return;
        }
    }

    int deleteMax() {
        int max = a[0]; // first element (Largest)
        a[0] = a[n]; // Remove first element with last element
        n--;
        int i = 0;

        while (i < n) {
            int latest = i;
            int leftChild = (2 * i + 1);
            int rightChild = (2 * i + 2);

            if (leftChild <= n && a[latest] < a[leftChild]) {
                latest = leftChild;
            } else if (rightChild <= n && a[latest] < a[rightChild]) {
                latest = rightChild;
            }

            if (latest != i) {
                swap(a, latest, i);
                i = latest;
            } else return max;
        }
        return max;
    }

    void swap(int[] a, int parent, int i) {
        int temp = a[parent];
        a[parent] = a[i];
        a[i] = temp;
    }
}
