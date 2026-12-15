// Purpose: Check membership quickly and enforce uniqueness using HashSet.
import java.util.HashSet;

public class HashSetDemo {
    public static void main(String[] args) {
        HashSet<String> codes = new HashSet<>();
        codes.add("CM401");
        codes.add("CM402");
        codes.add("CM401");

        System.out.println("=== HashSet Demo ===");
        System.out.println("Size: " + codes.size() + " | Contains CM402: " + codes.contains("CM402"));
    }
}
/* Expected Output:
=== HashSet Demo ===
Size: 2 | Contains CM402: true
*/
