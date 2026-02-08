package threading;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class CachedThreadPool {

    static void main() {
        ExecutorService pool = Executors.newCachedThreadPool();

        try {
            for (int i = 0; i < 100; i++) {
                pool.execute(new Task());
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        } finally {
            pool.shutdown();
        }
    }

    static class Task implements Runnable {
        @Override
        public void run() {
            System.out.println("Thread: " + Thread.currentThread().getName());
        }
    }
}
