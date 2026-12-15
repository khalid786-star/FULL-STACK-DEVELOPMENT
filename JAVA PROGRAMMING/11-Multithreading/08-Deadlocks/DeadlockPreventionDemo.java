// Purpose: Avoid deadlock safely by acquiring shared locks in a consistent global order.
public class DeadlockPreventionDemo {
    private static final Object LOCK_A = new Object();
    private static final Object LOCK_B = new Object();

    public static void main(String[] args) {
        System.out.println("=== Deadlock Prevention (Ordered Locking) ===");
        synchronized (LOCK_A) {
            System.out.println("Acquired LOCK_A first");
            synchronized (LOCK_B) {
                System.out.println("Acquired LOCK_B second -> no circular wait deadlock!");
            }
        }
    }
}
/* Expected Output:
=== Deadlock Prevention (Ordered Locking) ===
Acquired LOCK_A first
Acquired LOCK_B second -> no circular wait deadlock!
*/
