// Purpose: Prevent race conditions on a shared counter using a synchronized method.
public class SynchronizationDemo {
    static class Counter {
        int count = 0;

        synchronized void increment() {
            count++;
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Counter c = new Counter();
        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 500; i++) {
                c.increment();
            }
        });
        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 500; i++) {
                c.increment();
            }
        });
        t1.start();
        t2.start();
        t1.join();
        t2.join();

        System.out.println("=== Thread Synchronization ===");
        System.out.println("Final synchronized count: " + c.count);
    }
}
/* Expected Output:
=== Thread Synchronization ===
Final synchronized count: 1000
*/
