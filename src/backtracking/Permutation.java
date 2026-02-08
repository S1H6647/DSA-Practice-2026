package backtracking;

public class Permutation {
    static void main() {
        Permutation p = new Permutation();
        p.printPermutation("ABC", "");
    }

    void printPermutation(String string, String perm) {

//        if (perm.length() > 2 && perm.charAt(2) != 'A') return;

        if (string.isEmpty()) {
            System.out.println(perm);
        }

        for (int i = 0; i < string.length(); i++) {
            char current = string.charAt(i);
            String newString = string.substring(0, i) + string.substring(i + 1);
            printPermutation(newString, perm + current);
        }
    }


}