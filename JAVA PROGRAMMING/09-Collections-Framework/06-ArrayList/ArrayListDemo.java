// Purpose: Add, sort, and iterate items in an ArrayList.
import java.util.ArrayList;
import java.util.Collections;

public class ArrayListDemo {
    public static void main(String[] args) {
        ArrayList<Integer> marks = new ArrayList<>();
        marks.add(85);
        marks.add(72);
        marks.add(91);
        Collections.sort(marks);

        System.out.println("=== ArrayList Demo ===");
        System.out.println("Sorted Marks: " + marks);
    }
}
/* Expected Output:
=== ArrayList Demo ===
Sorted Marks: [72, 85, 91]
*/
