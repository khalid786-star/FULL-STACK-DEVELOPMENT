// Purpose: Populate a drop-down AWT Choice menu and read the selected branch.
import java.awt.Choice;

public class ChoiceControlDemo {
    public static void main(String[] args) {
        Choice branch = new Choice();
        branch.add("CSE");
        branch.add("ECE");
        branch.add("EEE");
        branch.select("CSE");

        System.out.println("=== AWT Choice Control ===");
        System.out.println("Options count: " + branch.getItemCount() + " | Selected: " + branch.getSelectedItem());
    }
}
/* Expected Output:
=== AWT Choice Control ===
Options count: 3 | Selected: CSE
*/
