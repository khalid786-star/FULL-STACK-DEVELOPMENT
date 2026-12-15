// Purpose: Traverse and conditionally print elements using Iterator.
import java.util.ArrayList;
import java.util.Iterator;

public class IteratorDemo {
    public static void main(String[] args) {
        ArrayList<String> labs = new ArrayList<>();
        labs.add("HTML");
        labs.add("Java");
        labs.add("DBMS");

        System.out.println("=== Iterator Demo ===");
        Iterator<String> it = labs.iterator();
        while (it.hasNext()) {
            System.out.println("Lab: " + it.next());
        }
    }
}
/* Expected Output:
=== Iterator Demo ===
Lab: HTML
Lab: Java
Lab: DBMS
*/
