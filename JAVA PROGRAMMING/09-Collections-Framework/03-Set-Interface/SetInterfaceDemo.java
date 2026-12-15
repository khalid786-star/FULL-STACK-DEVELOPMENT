// Purpose: Store unique values automatically using the Set interface.
import java.util.Set;
import java.util.LinkedHashSet;

public class SetInterfaceDemo {
    public static void main(String[] args) {
        Set<Integer> rolls = new LinkedHashSet<>();
        rolls.add(101);
        rolls.add(102);
        rolls.add(101); // Duplicate ignored

        System.out.println("=== Set Interface ===");
        System.out.println("Unique Roll Numbers: " + rolls);
    }
}
/* Expected Output:
=== Set Interface ===
Unique Roll Numbers: [101, 102]
*/
