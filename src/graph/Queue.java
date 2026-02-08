package graph;

public class Queue {
    int size;
    int front = -1;
    int rear = -1;
    int[] arr;

    public Queue(int size) {
        this.size = size;
        arr = new int[size];
    }

    public boolean isFull() {
        return front == (rear + 1) % size;
    }

    public boolean isEmpty() {
        return front == -1;
    }

    public void enqueue(int data) {
        if (isFull()) {
            System.out.println("The queue is full!");
            return;
        }
        if (isEmpty()) {
            rear = front = 0;
        } else rear = (rear + 1) % size;
        arr[rear] = data;
    }

    public int dequeue() {
        if (isEmpty()) {
            return -1;
        }

        int value = arr[front];

        if (front == rear) {
            front = rear = -1;
        } else front = (front + 1) % size;

        return value;
    }
}
