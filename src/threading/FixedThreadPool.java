package threading;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class FixedThreadPool {
    static void main() {
        // Ideal thread pool count (Using the available cores in the system
        int coreCount = Runtime.getRuntime().availableProcessors();

        // Create thread pool of 10 (Not more than 10 threads are used for 100 tasks)
        try (ExecutorService service = Executors.newFixedThreadPool(10)) {

            // Submit task for execution
            for (int i = 0; i < 100; i++) {
                System.out.print(i + " -> ");
                service.execute(new Task());
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    static class Task implements Runnable {
        @Override
        public void run() {
            System.out.println("Thread name: " + Thread.currentThread().getName());
        }
    }
}
