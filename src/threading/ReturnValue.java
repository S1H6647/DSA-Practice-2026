package threading;

import java.util.Random;
import java.util.concurrent.*;

public class ReturnValue {
    // Callable interface for returning values and future task (async operations)

    static void main() {
        ExecutorService service = Executors.newCachedThreadPool();

        Future<Character> future = service.submit(new Task());

        try {
            Character result = future.get();
            System.out.println(result);
        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
        } finally {
            service.shutdown();
        }
    }

    static class Task implements Callable<Character> {
        @Override
        public Character call() throws Exception {
            return (char) new Random().nextInt(32, 126);
        }
    }
}
