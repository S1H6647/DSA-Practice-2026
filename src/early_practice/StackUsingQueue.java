package early_practice;

public class StackUsingQueue {
    int size;
    Queue queue1 = new Queue(4);
    Queue queue2 = new Queue(4);

    StackUsingQueue(int size) {
        this.size = size;
    }

    static void main() {
        StackUsingQueue stack = new StackUsingQueue(4);
        stack.push(1);
        stack.push(2);
        stack.push(3);
        System.out.println("Popped value: " + stack.pop());
    }

    boolean isEmpty() {
        return queue1.isEmpty();
    }

    boolean isFull() {
        return queue1.isFull();
    }

    void push(int data) {
        if (isFull()) {
            System.out.println("The stack is full!");
        }
        queue2.enqueue(data);

        while (!queue1.isEmpty()) {
            queue2.enqueue(queue1.dequeue());
        }

        Queue temp = queue1;
        queue1 = queue2;
        queue2 = temp;
    }

    int pop() {
        if (isEmpty()) {
            return -1;
        }

        return queue1.dequeue();
    }
}
