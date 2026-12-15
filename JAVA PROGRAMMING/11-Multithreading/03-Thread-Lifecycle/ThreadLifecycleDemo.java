// Purpose: Observe NEW, RUNNABLE, and TERMINATED thread states.
public class ThreadLifecycleDemo {
    public static void main(String[] args) throws InterruptedException {
        Thread t = new Thread(() -> System.out.println("Running state inside run()"));
        System.out.println("=== Thread Lifecycle ===");
        System.out.println("Before start(): " + t.getState());
        t.start();
        t.join();
        System.out.println("After join(): " + t.getState());
    }
}
/* Expected Output:
=== Thread Lifecycle ===
Before start(): NEW
Running state inside run()
After join(): TERMINATED
*/
