package graph;

public class Stack {
    int size;
    int top = -1;
    int[] arr;

    Stack(int size) {
        this.size = size;
        arr = new int[size];
    }

    boolean isEmpty() {
        return top == -1;
    }

    boolean isFull() {
        return top == size - 1;
    }

    void push(int data) {
        if (isFull()) {
            System.out.println("The stack is full!");
        }
        arr[++top] = data;

    }

    int pop() {
        if (isEmpty()) {
            return -1;
        }
        return arr[top--];
    }

    int peek() {
        if (isEmpty()) {
            return -1;
        }
        return arr[top];
    }
}

