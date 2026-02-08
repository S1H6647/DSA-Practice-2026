package early_practice;

public class AVLTree {
    // Balancing factor = height of left subtree - height of right subtree

    int getHeight(Node node) {
        if (node == null) {
            return 0;
        }
        return node.height;
    }

    int getBalanceFactor(Node node) {
        if (node == null) {
            return 0;
        }
        return getHeight(node.left) - getHeight(node.right);
    }

    Node createAVLTree(Node root, int data) {
        if (root == null) {
            return new Node(data);
        }

        if (data < root.data) {
            root.left = createAVLTree(root.left, data);
        } else if (data > root.data) {
            root.right = createAVLTree(root.right, data);
        } else {
            return root;
        }

        root.height = 1 + Math.max(getHeight(root.left), getHeight(root.right));
        int balanceFactor = getBalanceFactor(root);

        // Case 1: LL
        if (balanceFactor > 1 && data < root.left.data) {
            return rightRotation(root);
        }

        // Case 2: LR
        if (balanceFactor > 1 && data > root.left.data) {
            root.left = leftRotation(root.left);
            return rightRotation(root);
        }

        // Case 3: RR
        if (balanceFactor < 1 && data > root.right.data) {
            return leftRotation(root);
        }

        // Case 4: RL
        if (balanceFactor < 1 && data < root.right.data) {
            root.right = rightRotation(root.right);
            return leftRotation(root);
        }
        return root;

    }

    Node rightRotation(Node y) {
        Node x = y.left;
        Node t1 = x.right;

        x.right = y;
        t1 = y.left;

        y.height = 1 + Math.max(getHeight(y.left), getHeight(y.right));
        x.height = 1 + Math.max(getHeight(x.left), getHeight(x.right));

        return x;
    }

    Node leftRotation(Node x) {
        Node y = x.right;
        Node t1 = y.left;

        y.left = x;
        t1 = x.right;

        x.height = 1 + Math.max(getHeight(x.left), getHeight(x.right));
        y.height = 1 + Math.max(getHeight(y.left), getHeight(y.right));

        return y;
    }

    static class Node {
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
