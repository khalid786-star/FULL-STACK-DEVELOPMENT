// Purpose: Demonstrate ordered access and duplicate allowance using List.
import java.util.List;
import java.util.ArrayList;

public class ListInterfaceDemo {
    public static void main(String[] args) {
        List<String> branches = new ArrayList<>();
        branches.add("CSE");
        branches.add("ECE");
        branches.add("CSE");

        System.out.println("=== List Interface ===");
        System.out.println("Branches: " + branches + " | Index 1: " + branches.get(1));
    }
}
/* Expected Output:
=== List Interface ===
Branches: [CSE, ECE, CSE] | Index 1: ECE
*/
