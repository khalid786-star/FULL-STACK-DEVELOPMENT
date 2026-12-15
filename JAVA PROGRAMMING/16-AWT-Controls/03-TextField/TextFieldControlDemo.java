// Purpose: Create and read/write text inside an AWT TextField control.
import java.awt.TextField;

public class TextFieldControlDemo {
    public static void main(String[] args) {
        TextField nameField = new TextField("Rahul Sharma", 20);
        System.out.println("=== AWT TextField Control ===");
        System.out.println("Text: " + nameField.getText() + " | Columns: " + nameField.getColumns());
    }
}
/* Expected Output:
=== AWT TextField Control ===
Text: Rahul Sharma | Columns: 20
*/
