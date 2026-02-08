package linked_list;

public class DoublyLinkedList {
    static void main() {
        Node node = new Node(0);
        Node node10 = node.addNode(10);
        Node node20 = node.addNode(20);
        Node node30 = node.addNode(30);


        node.removeNode(node20);
//        System.out.println(node30.prev.data);
        node.printNode();
    }

    public static class Node {
        Node head;
        Node tail;
        Node next;
        Node prev;
        int data;

        Node(int data) {
            this.data = data;
            this.head = null;
            this.tail = null;
        }

        Node addNode(int data) {
            Node newNode = new Node(data);

            if (head == null) {
                this.head = this.tail = newNode;
            } else {
                tail.next = newNode;
                newNode.prev = tail;
                tail = newNode;
            }
            return newNode;
        }

        void removeNode(Node node) {
            Node current = head;

            while (current.next != node) {
                current = current.next;
            }

            Node temp = current.next;
            current.next = temp.next;
            temp.next.prev = current;
            temp.next = temp.prev = null;
        }

        void printNode() {
            Node current = head;
            while (current != null) {
                System.out.print(current.data + " -> ");
                current = current.next;
            }
            System.out.println("null");
        }
    }
}
