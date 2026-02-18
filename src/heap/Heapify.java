package heap;

public class Heapify {
    static Max heap = new Max();

    static void main() {
        heap.insert(10);
        heap.insert(20);
        heap.insert(5);
        heap.insert(30);
        heap.insert(15);
        heap.insert(18);
        heap.insert(11);

        heap.print();

        Heapify h = new Heapify();

        // build max-heap
        h.buildMaxHeap(heap.a, heap.n);

        // sort
        h.heapSort();

        System.out.println();
        heap.print();
    }

    void buildMaxHeap(int[] arr, int n) {
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(arr, n, i);
        }
    }

    void heapify(int[] arr, int n, int i) {
        int largest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;

        if (left < n && arr[left] > arr[largest]) {
            largest = left;
        }
        if (right < n && arr[right] > arr[largest]) {
            largest = right;
        }

        if (largest != i) {
            heap.swap(arr, largest, i);
            heapify(arr, n, largest);
        }
    }

    void heapSort() {
        // heap.n should be size-1 or size? assume heap.n is size
        for (int i = heap.n - 1; i > 0; i--) {
            heap.swap(heap.a, 0, i);
            heapify(heap.a, i, 0); // heap size shrinks to i
        }
    }
}
