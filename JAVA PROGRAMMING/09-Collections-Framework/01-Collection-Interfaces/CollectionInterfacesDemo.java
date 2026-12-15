// Purpose: Use the root Collection interface reference to store and count items.
import java.util.Collection;
import java.util.ArrayList;

public class CollectionInterfacesDemo {
    public static void main(String[] args) {
        Collection<String> subjects = new ArrayList<>();
        subjects.add("Java");
        subjects.add("Python");
        subjects.add("DBMS");

        System.out.println("=== Collection Interface ===");
        System.out.println("Subjects: " + subjects + " | Size: " + subjects.size());
    }
}
/* Expected Output:
=== Collection Interface ===
Subjects: [Java, Python, DBMS] | Size: 3
*/
