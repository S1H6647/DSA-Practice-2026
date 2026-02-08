package tree;

public class AVLTree {
    static void main() {
        AVLTree tree = new AVLTree();
        Node root;

        // -------- LL CASE --------
        // Insert: 30, 20, 10
        root = null;
        root = tree.createAVLTree(root, 30);
        root = tree.createAVLTree(root, 20);
        root = tree.createAVLTree(root, 10);
        System.out.println("LL case root: " + root.data); // expected 20

        // -------- LR CASE --------
        // Insert: 30, 10, 20
        root = null;
        root = tree.createAVLTree(root, 30);
        root = tree.createAVLTree(root, 10);
        root = tree.createAVLTree(root, 20);
        System.out.println("LR case root: " + root.data); // expected 20

        // -------- RR CASE --------
        // Insert: 10, 20, 30
        root = null;
        root = tree.createAVLTree(root, 10);
        root = tree.createAVLTree(root, 20);
        root = tree.createAVLTree(root, 30);
        System.out.println("RR case root: " + root.data); // expected 20

        // -------- RL CASE --------
        // Insert: 10, 30, 20
        root = null;
        root = tree.createAVLTree(root, 10);
        root = tree.createAVLTree(root, 30);
        root = tree.createAVLTree(root, 20);
        System.out.println("RL case root: " + root.data); // expected 20
    }

    int getHeight(Node node) {
        if (node == null) {
            return 0;
        }
        return node.height;
    }

    int getBalancingFactor(Node node) {
        if (node == null) {
            return 0;
        }
        return getHeight(node.left) - getHeight(node.right);
    }

    Node createAVLTree(Node root, int data) {
        if (root == null) {
            return new Node(data);
        } else if (data < root.data) {
            root.left = createAVLTree(root.left, data);
        } else if (data > root.data) {
            root.right = createAVLTree(root.right, data);
        } else return root;

        root.height = 1 + Math.max(getHeight(root.left), getHeight(root.right));
        int balancingFactor = getBalancingFactor(root);

        // Case 1: LL : right rotation
        if (balancingFactor > 1 && data < root.left.data) {
            return rightRotation(root);
        }

        // Case 2: LR
        if (balancingFactor > 1 && data > root.left.data) {
            root.left = leftRotation(root.left);
            return rightRotation(root);
        }

        // Case 3 : RR
        if (balancingFactor < 0 && data > root.right.data) {
            return leftRotation(root);
        }

        // Case 4 : RL
        if (balancingFactor < 0 && data < root.right.data) {
            root.right = rightRotation(root.right);
            return leftRotation(root);
        }
        return root;
    }

    Node rightRotation(Node y) {
        Node x = y.left;
        Node tempNode = x.right;

        x.right = y;
        y.left = tempNode;

        y.height = 1 + Math.max(getHeight(y.left), getHeight(y.right));
        x.height = 1 + Math.max(getHeight(x.left), getHeight(x.right));

        return x;
    }

    Node leftRotation(Node x) {
        Node y = x.right;
        Node tempNode = y.left;

        y.left = x;
        x.right = tempNode;

        x.height = 1 + Math.max(getHeight(x.left), getHeight(x.right));
        y.height = 1 + Math.max(getHeight(y.left), getHeight(y.right));

        return y;
    }

    class Node {
        int data;
        int height;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
            this.height = 1;
            this.left = null;
            this.right = null;
        }
    }
}
