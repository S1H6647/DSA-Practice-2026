package early_practice;

public class Queue {
    int size;
    int front = -1;
    int rear = -1;
    int[] arr;

    Queue(int size) {
        this.size = size;
        arr = new int[size];
    }

    static void main() {
        Queue queue = new Queue(4);
        queue.enqueue(1);
        queue.enqueue(2);
        System.out.println(queue.dequeue());
        queue.enqueue(3);
        queue.enqueue(4);
//        System.out.println(queue.dequeue());
//        System.out.println(queue.dequeue());
        queue.enqueue(5);

        queue.display();
    }

    boolean isFull() {
        return front == (rear + 1) % size;
    }

    boolean isEmpty() {
        return front == -1;
    }

    void enqueue(int data) {
        if (isFull()) {
            System.out.println("The queue is full!");
            return;
        }
        if (isEmpty()) {
            rear = front = 0;
        } else rear = (rear + 1) % size;
        arr[rear] = data;
    }

    int dequeue() {
        if (isEmpty()) {
            return -1;
        }

        int value = arr[front];

        if (front == rear) {
            front = rear = -1;
        } else front = (front + 1) % size;

        return value;
    }

    void display() {
        if (isEmpty()) return;

        int i = front;
        while (true) {
            System.out.print(arr[i] + " ");
            if (i == rear) break;
            i = (i + 1) % size;
        }
        System.out.println();
    }

}
