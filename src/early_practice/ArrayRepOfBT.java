package early_practice;

public class ArrayRepOfBT {
    /**
     * Stating from 0
     * leftChild = 2 * i + 1
     * rightChild = 2 * i + 2
     * parent = (i - 1) / 2
     */

    static void main() {
        int[] a = new int[]{0, 1, 2, 3, 4, 5, 6};

        System.out.println(leftChild(a, 2));
        System.out.println(rightChild(a, 1));
        System.out.println(findParent(a, 4));


    }

    static int leftChild(int[] a, int parent) {
        return a[2 * parent + 1];
    }

    static int rightChild(int[] a, int parent) {
        return a[2 * parent + 2];
    }

    static int findParent(int[] a, int child) {
        return (child - 1) / 2;
    }

}
