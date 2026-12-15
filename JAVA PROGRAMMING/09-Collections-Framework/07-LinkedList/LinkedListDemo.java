// Purpose: Add elements to first and last positions using LinkedList.
import java.util.LinkedList;

public class LinkedListDemo {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>();
        list.add("Java");
        list.addFirst("HTML");
        list.addLast("Python");

        System.out.println("=== LinkedList Demo ===");
        System.out.println("List: " + list + " | First: " + list.getFirst());
    }
}
/* Expected Output:
=== LinkedList Demo ===
List: [HTML, Java, Python] | First: HTML
*/
