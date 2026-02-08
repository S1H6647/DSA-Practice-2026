package hashing;

public class DoubleHashing {
    int[] location;
    int i = 0;
    int m = 10;

    DoubleHashing() {
        location = new int[m];
    }

    static void main() {
        DoubleHashing dh = new DoubleHashing();
        dh.insert(3);
        dh.insert(2);
        dh.insert(6);
        dh.insert(11);

        dh.print();
    }

    void insert(int data) {
        int encryptedIndex = hash1(data);

        while (location[encryptedIndex] != 0) {
            encryptedIndex = (location[encryptedIndex] + i * hash2(data)) % m;
        }
        location[encryptedIndex] = data;
    }

    int hash1(int data) {
        return (2 * data + 3) % m;
    }

    int hash2(int data) {
        return (2 * data + 3) % m;
    }

    void print() {
        for (int j = 0; j < m; j++) {
            System.out.println(j + " -> " + location[j]);
        }
    }
}
