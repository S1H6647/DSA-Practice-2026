package expressions;

public class Stack {
    int size;
    int[] arr;
    int top = -1;

    Stack(int size) {
        this.size = size;
        arr = new int[size];
    }

    static void main() {
        Stack stack = new Stack(3);
        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println("Popped: " + stack.pop());

        stack.push(40);

        for (int i = 0; i < stack.size; i++) {
            System.out.println(stack.arr[i]);
        }
    }

    boolean isFull() {
        return top == arr.length - 1;
    }

    boolean isEmpty() {
        return top == -1;
    }

    void push(int data) {
        if (isFull()) {
            System.out.println("Stack is full");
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
