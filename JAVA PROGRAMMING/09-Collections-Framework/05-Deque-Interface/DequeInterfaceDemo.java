// Purpose: Insert and inspect elements at both front and rear ends using ArrayDeque.
import java.util.Deque;
import java.util.ArrayDeque;

public class DequeInterfaceDemo {
    public static void main(String[] args) {
        Deque<String> deque = new ArrayDeque<>();
        deque.addFirst("Front");
        deque.addLast("Rear");

        System.out.println("=== Deque Interface ===");
        System.out.println("Deque contents: " + deque);
        System.out.println("Removed last: " + deque.removeLast());
    }
}
/* Expected Output:
=== Deque Interface ===
Deque contents: [Front, Rear]
Removed last: Rear
*/
