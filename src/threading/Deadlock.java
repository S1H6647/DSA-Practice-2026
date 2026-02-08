package threading;


import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Deadlock {
    static void transfer(Account from, Account to, int amount) {

        Account first = (from.getId() < to.getId()) ? from : to;
        Account second = (from.getId() < to.getId()) ? to : from;

        // 1st lock
        synchronized (first) {
            sleep(100);               // widen the timing window
            // 2nd lock (may block forever if 'to' is already held)
            synchronized (second) {
                from.withdraw(amount);
                to.deposit(amount);
                System.out.printf("Moved %d from %d to %d%n", amount,
                        from.getId(), to.getId());
            }
        }
    }

    public static void main(String[] args) {
        Account acc1 = new Account(1, 1000);
        Account acc2 = new Account(2, 1000);

        ExecutorService pool = Executors.newFixedThreadPool(2);
        // Tx‑A: 1  → 2   (locks acc1 then acc2)
        pool.submit(() -> transfer(acc1, acc2, 100));

        // Tx‑B: 2  → 1   (locks acc2 then acc1)   ← opposite order!
        pool.submit(() -> transfer(acc2, acc1, 200));

        pool.shutdown();
    }

    private static void sleep(long ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException ignored) {
        }

    }

    static class Account {
        private final int id;
        private int balance;

        Account(int id, int balance) {
            this.id = id;
            this.balance = balance;
        }

        public int getId() {
            return id;
        }

        public synchronized void deposit(int amount) {
            balance += amount;
        }

        public synchronized void withdraw(int amount) {
            balance -= amount;
        }
    }
}