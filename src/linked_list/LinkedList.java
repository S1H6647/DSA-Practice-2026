package linked_list;

public class LinkedList {
    static void main() {
        Node root = new Node(10);
        Node node10 = root.addNode(10);
        Node node20 = root.addNode(20);
        Node node30 = root.addNode(30);
        Node node40 = root.addNode(40);

        root.next = root.head; // Now 10 points to 20
        node40.next = node20;

//        System.out.println(node10);
//        root.addNodeAtPosition(2, 50);
//        root.deleteNodeAtPosition(3);
//        root.removeNodeFromHead();
//        root.removeNodeFromTail();
//        root.insertDataBeforeNode(25, node30);
//        root.removeNodeBeforeNode(node30);
//        root.removeNode(node30);
//        root.insertNodeAfterNode(60, node30);
        System.out.println(root.cycleDetection(root));
//        root.printList();
    }

    public static class Node {
        Node next;
        int data;
        Node head = null;
        Node tail = null;

        public Node(int data) {
            this.data = data;
            next = null;
        }

        Node addNode(int data) {
            Node newNode = new Node(data);

            if (head == null) {
                this.head = this.tail = newNode;
            } else {
                tail.next = newNode;
                tail = newNode;
            }

            return newNode;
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
    }
}
