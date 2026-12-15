// Purpose: Demonstrate FIFO queue operations offer(), peek(), and poll().
import java.util.Queue;
import java.util.LinkedList;

public class QueueInterfaceDemo {
    public static void main(String[] args) {
        Queue<String> queue = new LinkedList<>();
        queue.offer("Student-1");
        queue.offer("Student-2");

        System.out.println("=== Queue Interface ===");
        System.out.println("Front (peek): " + queue.peek());
        System.out.println("Served (poll): " + queue.poll());
        System.out.println("Remaining queue: " + queue);
    }
}
/* Expected Output:
=== Queue Interface ===
Front (peek): Student-1
Served (poll): Student-1
Remaining queue: [Student-2]
*/
