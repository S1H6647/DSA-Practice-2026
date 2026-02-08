package hashing;

public class LinkedList {
    Node head = null;
    Node tail = null;

    void addNode(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            this.head = this.tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
    }

    void printList() {
        Node current = head;
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.print("null");
    }

    public static class Node {
        Node next;
        int data;

        public Node(int data) {
            this.data = data;
            next = null;
        }
    }
}
