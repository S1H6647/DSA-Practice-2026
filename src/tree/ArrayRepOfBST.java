package tree;

public class ArrayRepOfBST {
    static int[] arr = new int[7];

    static void main() {
        BinarySearchTree tree = new BinarySearchTree();

        BinarySearchTree.Node root = tree.createTree(null, 8);

        root.left = tree.createTree(root.left, 3);
        root.right = tree.createTree(root.right, 10);

        root.left.left = tree.createTree(root.left.left, 1);
        root.left.right = tree.createTree(root.left.right, 6);

        root.right.left = tree.createTree(root.right.left, 9);
        root.right.right = tree.createTree(root.right.right, 14);

//        tree.inorder(root);

        storeInArray(root, 0);

        System.out.println("Array representation: ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        int leftChild = findLeftChild(root, 10);
        System.out.println("Left Child: " + leftChild);

        int rightChild = findLeftChild(root, 10);
        System.out.println("Left Child: " + rightChild);

        int parent = findParent(root, 6);
        System.out.println("Parent: " + parent);
    }

    static void storeInArray(BinarySearchTree.Node root, int index) {
        if (root == null || index >= arr.length) return;

        arr[index] = root.data;

        storeInArray(root.left, 2 * index + 1);
        storeInArray(root.right, 2 * index + 2);
    }

    static int findIndex(int data) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == data)
                return i;
        }
        return -1;
    }

    static int findLeftChild(BinarySearchTree.Node root, int data) {
        if (root == null) return 0;
        int parentIndex = findIndex(data);
        int leftChild = 2 * parentIndex + 1;
        return arr[leftChild];
    }

    static int findRightChild(BinarySearchTree.Node root, int data) {
        if (root == null) return 0;
        int parentIndex = findIndex(data);
        int leftChild = 2 * parentIndex + 2;
        return arr[leftChild];
    }

    static int findParent(BinarySearchTree.Node root, int data) {
        if (root == null) return -1;
        int index = findIndex(data);
        return arr[(index - 1) / 2];
    }


}
