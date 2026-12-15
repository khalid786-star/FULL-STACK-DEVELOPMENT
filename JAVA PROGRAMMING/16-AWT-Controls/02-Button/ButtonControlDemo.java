// Purpose: Create and inspect an AWT Button control label.
import java.awt.Button;

public class ButtonControlDemo {
    public static void main(String[] args) {
        Button btn = new Button("Submit Form");
        System.out.println("=== AWT Button Control ===");
        System.out.println("Button label: " + btn.getLabel() + " | Enabled: " + btn.isEnabled());
    }
}
/* Expected Output:
=== AWT Button Control ===
Button label: Submit Form | Enabled: true
*/
