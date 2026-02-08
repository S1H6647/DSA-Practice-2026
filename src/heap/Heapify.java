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

        Heapify heapify = new Heapify();
        heapify.heapify(heap.a, heap.n, 0);

        heap.print();

        heapify.heapSort();
    }

    void heapify(int[] a, int n, int i) {
        int latest = i;
        int leftChild = 2 * i + 1;
        int rightChild = 2 * i + 2;

        if (leftChild < n && a[leftChild] > a[latest]) {
            latest = leftChild;
        } else if (rightChild < n && a[rightChild] > a[latest]) {
            latest = rightChild;
        }

        if (latest != i) {
            heap.swap(a, latest, i);
            heapify(a, n, latest);
        }
    }

    void heapSort() {
        for (int i = heap.n; i > 0; i--) {
            heap.swap(heap.a, 0, i);
            heapify(heap.a, i, 0);
        }

        System.out.println();
        heap.print();
    }
}
