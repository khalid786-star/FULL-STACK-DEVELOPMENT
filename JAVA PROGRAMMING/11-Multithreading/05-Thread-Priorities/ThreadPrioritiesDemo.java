// Purpose: Configure and display MIN_PRIORITY, NORM_PRIORITY, and MAX_PRIORITY.
public class ThreadPrioritiesDemo {
    public static void main(String[] args) {
        Thread low = new Thread(() -> {});
        Thread high = new Thread(() -> {});
        low.setPriority(Thread.MIN_PRIORITY);
        high.setPriority(Thread.MAX_PRIORITY);

        System.out.println("=== Thread Priorities ===");
        System.out.println("Low priority: " + low.getPriority());
        System.out.println("Default norm priority: " + Thread.NORM_PRIORITY);
        System.out.println("High priority: " + high.getPriority());
    }
}
/* Expected Output:
=== Thread Priorities ===
Low priority: 1
Default norm priority: 5
High priority: 10
*/
