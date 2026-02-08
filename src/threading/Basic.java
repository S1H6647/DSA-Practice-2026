package threading;

public class Basic implements Runnable {
    static void main() {
        Thread t1 = new Thread(new Basic());
        t1.start();
        System.out.println("Thread in main method: " + Thread.currentThread().getName());

        loop();
    }

    static void loop() {
        for (int i = 0; i < 10; i++) {
            Thread t = new Thread(new Basic());
            t.start();
        }
    }

    @Override
    public void run() {
        System.out.println("Child thread: " + Thread.currentThread().getName());
    }
}
