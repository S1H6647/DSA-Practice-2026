package hashing;

public class LinearProbing {
    int[] location;
    int i = 0;
    int m = 10;

    LinearProbing() {
        location = new int[m];
    }

    static void main() {
        LinearProbing linear = new LinearProbing();
        linear.insert(3);
        linear.insert(2);
        linear.insert(6);
        linear.insert(11);

        linear.print();
    }

    void insert(int data) {
        int encryptedIndex = hash(data);

        while (location[encryptedIndex] != 0) {
            encryptedIndex = (location[encryptedIndex] + i) % m;
        }
        location[encryptedIndex] = data;
    }

    int hash(int data) {
        return (2 * data + 3) % m;
    }

    void print() {
        for (int j = 0; j < m; j++) {
            System.out.println(j + " -> " + location[j]);
        }
    }
}
