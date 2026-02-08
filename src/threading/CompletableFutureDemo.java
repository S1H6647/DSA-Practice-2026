package threading;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class CompletableFutureDemo {

    static void main() {
        List<Integer> numList = Arrays.asList(1, 2, 3, 4);

        // Kick off the sum calculation on a worker thread
        CompletableFuture<Integer> sumFuture =
                CompletableFuture.supplyAsync(() -> calculateSum(numList));

        // Square the sum when it arrives (still off the main thread)
        CompletableFuture<Integer> squaredSum =
                sumFuture.thenApplyAsync(result -> result * result);

        // Print the final value, still without blocking the main thread
        CompletableFuture<Void> printResultFuture =
                squaredSum.thenAcceptAsync(result -> System.out.println("res = " + result));

        // A quick log so you can see the main thread is free right away
        System.out.println("Main thread is continuing…");

        // Wait for the async pipeline to finish before exiting
        printResultFuture.join();
    }

    /**
     * Adds up all integers in the list using a classic for‑loop.
     */

    public static int calculateSum(List<Integer> numbers) {
        System.out.println("Calculating sum…");

        // Pretend this work takes time (e.g., a database call)
        try {
            Thread.sleep(200);
        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
            return 0; // choose a sensible fallback
        }


        int total = 0;
        for (int n : numbers) {      // plain old loop; easy to debug and read
            total += n;
        }
        return total;
    }
}