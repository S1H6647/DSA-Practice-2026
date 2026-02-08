package early_practice;

public class BinarySearchTree {
    static void main() {
        /*
         *          50
         *         /  \
         *        40    60
         *       /  \
         *     30    45
         *           / \
         *         44  47
         */
        BinarySearchTree t = new BinarySearchTree();
        Node root = t.createTree(null, 50);

        root.left = t.createTree(root.left, 40);
        root.right = t.createTree(root.right, 60);

        root.left.left = t.createTree(root.left.left, 30);
        root.left.right = t.createTree(root.left.right, 45);

        root.left.right.left = t.createTree(root.left.right.left, 44);
        root.left.right.right = t.createTree(root.left.right.right, 47);

        System.out.println(root.data);

        System.out.println(root.left.data);
        System.out.println(root.right.data);

        System.out.println(root.left.left.data);
        System.out.println(root.left.right.data);

        System.out.println(root.left.right.left.data);
        System.out.println(root.left.right.right.data);

        int rdn = t.deleteTree(root.left, 45).data;
        System.out.println("Node replacing the deleted node: " + rdn);
    }

    Node createTree(Node root, int data) {
        if (root == null) {
            return new Node(data);
        }
        if (data < root.data) {
            root.left = createTree(root.left, data);
        } else if (data > root.data) {
            root.right = createTree(root.right, data);
        }
        return root;
    }

    Node deleteTree(Node root, int data) {
        if (root == null) {
            return new Node(data);
        }
        if (data < root.data) {
            root.left = createTree(root.left, data);
        } else if (data > root.data) {
            root.right = createTree(root.right, data);
        }
        // right child exists
        else if (root.left == null) {
            return root.right;
        }
        // left child exists
        else if (root.right == null) {
            return root.left;
        } else {
            // Find the largest node from left subtree
            int maxLeftNodeData = findMaxNode(root.left);
            root.data = maxLeftNodeData;
            root.left = deleteTree(root.left, maxLeftNodeData);
        }
        return root;
    }

    int findMaxNode(Node node) {
        if (node == null) {
            return -1;
        }
        while (node.right != null) {
            node = node.right;
        }
        return node.data;
    }

    static class Node {
        int data;
        Node left;
        Node right;

        public Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }
}
