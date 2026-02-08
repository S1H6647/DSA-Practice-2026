static ExecutorService pool = Executors.newCachedThreadPool();

public static Future<Integer> fib(int n) {
    return pool.submit(() -> {
        if (n <= 1) return n;

        Future<Integer> f1 = fib(n - 1);
        Future<Integer> f2 = fib(n - 2);

        return f1.get() + f2.get();
    });
}

void main() throws Exception {
    int n = 100;
    System.out.println(fib(n).get());
    pool.shutdown();
}
