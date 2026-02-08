package threading;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public class ScheduledThreadPool {

    public static void main(String[] args) {
        ScheduledExecutorService service = Executors.newScheduledThreadPool(2);

        // Run once after 10s
        service.schedule(() -> System.out.println("Runs once after delay"),
                10, TimeUnit.SECONDS);

        // Fixed rate: start after 15s, then every 10s (start-to-start)
        ScheduledFuture<?> fixedRate = service.scheduleAtFixedRate(() -> {
            try {
                System.out.println("Heartbeat check: " + Thread.currentThread().getName());
            } catch (Exception e) {
                e.printStackTrace(); // don't throw, or periodic task stops
            }
        }, 15, 10, TimeUnit.SECONDS);

        // Fixed delay: start after 5s, then 10s after each completion
        ScheduledFuture<?> fixedDelay = service.scheduleWithFixedDelay(() -> {
            try {
                System.out.println("Background cleanup: " + Thread.currentThread().getName());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }, 5, 10, TimeUnit.SECONDS);

        // Keep main alive for demo, then shut down cleanly
        try {
            TimeUnit.SECONDS.sleep(60);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            fixedRate.cancel(false);
            fixedDelay.cancel(false);
            service.shutdown();
        }
    }
}
