package tree;

public class BinarySearchTree {
    static void main() {
        /*
         *          50
         *         /  \
         *        40    60
         *       /  \
         *     30    45
         *    / \
         *  20  35
         */
        BinarySearchTree tree = new BinarySearchTree();

        Node root = tree.createTree(null, 50);

        root.left = tree.createTree(root.left, 40);
        root.right = tree.createTree(root.right, 60);

        root.left.left = tree.createTree(root.left.left, 30);
        root.left.right = tree.createTree(root.left.right, 45);

        root.left.right.left = tree.createTree(root.left.left.left, 20);
        root.left.right.right = tree.createTree(root.left.left.right, 35);

        System.out.println(root.data);

        System.out.println(root.left.data);
        System.out.println(root.right.data);

        System.out.println(root.left.left.data);
        System.out.println(root.left.right.data);

        System.out.println(root.left.right.left.data);
        System.out.println(root.left.right.right.data);

        Node replacer = tree.deleteTree(root.left, root.left.left.data);
        System.out.println("Node that will replace the deleted node: " + replacer.data);
    }

    Node createTree(Node root, int data) {
        if (root == null) {
            return new Node(data);
        } else if (data < root.data) {
            root.left = createTree(root.left, data);
        } else if (data > root.data) {
            root.right = createTree(root.right, data);
        }
        return root;
    }

    Node deleteTree(Node root, int data) {
        if (root == null) return null;

        if (data < root.data) {
            root.left = deleteTree(root.left, data);
        } else if (data > root.data) {
            root.right = deleteTree(root.right, data);
        } else {
            // Node to delete found
            if (root.left == null) return root.right;
            if (root.right == null) return root.left;

            // Node with two children
            int maxNodeData = findMaxNode(root.left);
            root.data = maxNodeData;
            root.left = deleteTree(root.left, maxNodeData);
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

    void inorder(Node root) {
        if (root == null) return;
        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    void preorder(Node root) {
        if (root == null) return;
        System.out.print(root.data + " ");
        inorder(root.left);
        inorder(root.right);
    }

    void postorder(Node root) {
        if (root == null) return;
        inorder(root.left);
        inorder(root.right);
        System.out.print(root.data + " ");
    }

    public class Node {
        Node left;
        Node right;
        int data;

        Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }
}
