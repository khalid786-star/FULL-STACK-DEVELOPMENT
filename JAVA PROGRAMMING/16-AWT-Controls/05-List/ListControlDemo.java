// Purpose: Populate and query selectable items in an AWT List control.
import java.awt.List;

public class ListControlDemo {
    public static void main(String[] args) {
        List subjects = new List(4, true);
        subjects.add("HTML");
        subjects.add("Java");
        subjects.add("Python");
        subjects.select(1);

        System.out.println("=== AWT List Control ===");
        System.out.println("Total items: " + subjects.getItemCount() + " | Selected: " + subjects.getSelectedItem());
    }
}
/* Expected Output:
=== AWT List Control ===
Total items: 3 | Selected: Java
*/
