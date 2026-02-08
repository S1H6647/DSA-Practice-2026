package heap;

public class PriorityQueue {
    Max heap = new Max();

    static void main() {
        PriorityQueue queue = new PriorityQueue();

        queue.enqueue(30);
        queue.enqueue(40);
        queue.enqueue(50);
        queue.enqueue(10);
        queue.enqueue(20);

        System.out.println("Dequeued item: " + queue.dequeue());
        System.out.println("Dequeued item: " + queue.dequeue());
        System.out.println("Dequeued item: " + queue.dequeue());
        System.out.println("Dequeued item: " + queue.dequeue());
        System.out.println("Dequeued item: " + queue.dequeue());
    }

    void enqueue(int data) {
        heap.insert(data);
    }

    int dequeue() {
        return heap.delete();
    }

    boolean isEmpty() {
        return heap.n == -1;
    }

    int peek() {
        return heap.a[0];
    }
}
