package early_practice;

public class PriorityQueue {
    MaxHeap heap = new MaxHeap();

    static void main() {
        PriorityQueue queue = new PriorityQueue();

        queue.enqueue(30);
        queue.enqueue(40);
        queue.enqueue(50);
        queue.enqueue(10);
        queue.enqueue(20);

        System.out.println(queue.dequeue());
    }

    void enqueue(int data) {
        heap.createMaxHeap(data);
    }

    int dequeue() {
        return heap.deleteMax();
    }

    int peek() {
        return heap.a[0];
    }

    boolean isEmpty() {
        return heap.n == -1;
    }
}
