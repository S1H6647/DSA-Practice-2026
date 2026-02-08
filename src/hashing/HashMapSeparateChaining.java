package hashing;

import java.util.LinkedList;

public class HashMapSeparateChaining {
    LinkedList[] hashtable;
    int m = 10;

    HashMapSeparateChaining() {
        hashtable = new LinkedList[m];

        for (int i = 0; i < m; i++) {
            hashtable[i] = new LinkedList<>();
        }
    }

    static void main() {
        HashMapSeparateChaining map = new HashMapSeparateChaining();

        map.insert(3);
        map.insert(2);
        map.insert(9);
        map.insert(6);
        map.insert(11);
        map.insert(13);
        map.insert(17);
        map.insert(12);

        map.print();
    }

    void insert(int data) {
        int encryptedIndex = encrypt(data);
        hashtable[encryptedIndex].add(data);
    }

    int encrypt(int data) {
        return (2 * data + 3) % m;
    }

    void print() {
        for (int i = 0; i < m; i++) {
            System.out.println(i + " -> " + hashtable[i]);
        }
    }
}
