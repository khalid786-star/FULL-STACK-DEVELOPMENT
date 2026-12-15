// Purpose: Inspect TIMED_WAITING state using Thread.sleep() and join().
public class ThreadStatesDemo {
    public static void main(String[] args) throws InterruptedException {
        Thread sleeper = new Thread(() -> {
            try {
                Thread.sleep(60);
            } catch (InterruptedException ignored) {
            }
        });
        System.out.println("=== Thread States ===");
        sleeper.start();
        Thread.sleep(20);
        System.out.println("During sleep: " + sleeper.getState());
        sleeper.join();
        System.out.println("After completion: " + sleeper.getState());
    }
}
/* Expected Output:
=== Thread States ===
During sleep: TIMED_WAITING
After completion: TERMINATED
*/
