package threading;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class SingleThreadedPool {

    static void main() {
        ExecutorService service = Executors.newSingleThreadExecutor();

        for (int i = 0; i < 5; i++) {
            int taskId = i;

            service.submit(() -> {
                System.out.println(
                        "Task " + taskId +
                                " executed by " + Thread.currentThread().getName()
                );
            });
        }
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        service.shutdown();
    }
}
