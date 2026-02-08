package hashing;

public class QuadraticProbing {
    int[] location;
    int i = 0;
    int m = 10;

    QuadraticProbing() {
        location = new int[m];
    }

    static void main() {
        QuadraticProbing quadratic = new QuadraticProbing();
        quadratic.insert(3);
        quadratic.insert(2);
        quadratic.insert(6);
        quadratic.insert(11);

        quadratic.print();
    }

    void insert(int data) {
        int encryptedIndex = hash(data);

        while (location[encryptedIndex] != 0) {
            encryptedIndex = (location[encryptedIndex] + (i * i)) % m;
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
