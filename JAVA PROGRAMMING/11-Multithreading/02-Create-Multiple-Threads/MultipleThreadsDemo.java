// Purpose: Run two threads sequentially-deterministic via join() using Runnable.
public class MultipleThreadsDemo {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== Create Multiple Threads ===");
        Thread t1 = new Thread(() -> System.out.println("Task A finished"));
        Thread t2 = new Thread(() -> System.out.println("Task B finished"));
        t1.start();
        t1.join();
        t2.start();
        t2.join();
    }
}
/* Expected Output:
=== Create Multiple Threads ===
Task A finished
Task B finished
*/
