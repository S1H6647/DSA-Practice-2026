package heap;

public class Max {
    public int[] a = new int[7];
    public int n = -1;

    static void main() {
        Max heap = new Max();

        heap.insert(10);
        heap.insert(20);
        heap.insert(5);
        heap.insert(30);
        heap.insert(15);
        heap.insert(18);
        heap.insert(11);

        heap.print();

        System.out.println();

        int max = heap.delete();
        System.out.println("Max: " + max);

//        heap.print();
    }

    void insert(int data) {
        a[++n] = data;
        int i = n;
        while (i > 0) {
            int parent = (i - 1) / 2;
            if (a[parent] < a[i]) {
                swap(a, parent, i);
                i = parent;
            } else return;
        }
    }

    int delete() {
        int max = a[0];
        a[0] = a[n--];
        int i = 0;

        while (i < n) {
            int latest = i;
            int leftChild = 2 * i + 1;
            int rightChild = 2 * i + 2;

            if (leftChild <= n && a[latest] < a[leftChild]) {
                latest = leftChild;
            }
            if (rightChild <= n && a[latest] < a[rightChild]) {
                latest = rightChild;
            }

            if (latest != i) {
                swap(a, latest, i);
                i = latest;
            } else return max;
        }

        return max;
    }

    void swap(int[] a, int parent, int i) {
        int temp = a[parent];
        a[parent] = a[i];
        a[i] = temp;
    }

    void print() {
        for (int j : a) {
            System.out.print(j + " ");
        }
    }
}
