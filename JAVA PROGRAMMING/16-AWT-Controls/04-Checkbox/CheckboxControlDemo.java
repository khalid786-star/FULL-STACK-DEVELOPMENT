// Purpose: Create selected and unselected AWT Checkbox controls.
import java.awt.Checkbox;

public class CheckboxControlDemo {
    public static void main(String[] args) {
        Checkbox javaBox = new Checkbox("Java", true);
        Checkbox pythonBox = new Checkbox("Python", false);

        System.out.println("=== AWT Checkbox Control ===");
        System.out.println(javaBox.getLabel() + " selected? " + javaBox.getState());
        System.out.println(pythonBox.getLabel() + " selected? " + pythonBox.getState());
    }
}
/* Expected Output:
=== AWT Checkbox Control ===
Java selected? true
Python selected? false
*/
