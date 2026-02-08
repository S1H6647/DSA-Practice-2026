package graph;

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

    void addNodeAtPosition(int position, int data) {
        Node newNode = new Node(data);
        if (position == 1) {
            newNode.next = head.next;
            head.next = newNode;
        } else {
            Node current = head;
            for (int i = 0; i < (position - 1); i++) {
                current = current.next;
            }
            newNode.next = current.next;
            current.next = newNode;
        }
    }

    void deleteNodeAtPosition(int position) {
        Node current = head;
        for (int i = 0; i < (position - 1); i++) {
            current = current.next;
        }
        Node temp = current.next; // Node to be removed
        current.next = temp.next;
        temp.next = null;
    }

    void removeNodeFromHead() {
        if (head == null) return;

        if (head == tail) {
            head = tail = null;
        }

        Node current = head;
        Node temp = current.next;
        current.next = temp.next;
        temp.next = null;
    }

    void removeNodeFromTail() {
        if (head == null) return;

        if (head == tail) {
            head = tail = null;
        }

        Node current = head;
        while (current.next != tail) {
            current = current.next;
        }
        current.next = null;
    }

    void insertDataBeforeNode(int data, Node node) {
        Node newNode = new Node(data);
        Node current = head;

        while (current.next != node) {
            current = current.next;
        }

        newNode.next = current.next;
        current.next = newNode;
    }

    void removeNodeBeforeNode(Node node) {
        Node previous = head;
        Node current = head.next;

        while (current.next != node && current.next != null) {
            previous = current;
            current = current.next;
        }

        if (current.next == node) {
            previous.next = current.next;
            current.next = null;
        }
    }

    void removeNode(Node node) {
        if (node == null) return;

        Node current = head;
        while (current.next != node) {
            current = current.next;
        }

        Node temp = current.next;
        current.next = temp.next;
        temp.next = null;
    }

    void insertNodeAfterNode(int data, Node node) {
        Node newNode = new Node(data);
        if (node == null) return;

        newNode.next = node.next;
        node.next = newNode;

        if (node == tail) {
            tail = newNode;
        }
    }

    boolean cycleDetection(Node head) {
        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) {
                return true;
            }
        }
        return false;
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
