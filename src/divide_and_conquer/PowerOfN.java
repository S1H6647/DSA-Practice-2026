package divide_and_conquer;

public class PowerOfN {
    static void main() {
        PowerOfN p = new PowerOfN();
        System.out.println(p.partition(4, 2));
    }

    int partition(int n, int pow) {
        if (pow == 0) return 1;
        int half = partition(n, pow / 2);
        if (pow % 2 == 0) {
            return half * half;
        } else return n * half * half;
    }
}
