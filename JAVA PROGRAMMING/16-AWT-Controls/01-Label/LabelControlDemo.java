// Purpose: Create and configure an AWT Label control.
import java.awt.Label;

public class LabelControlDemo {
    public static void main(String[] args) {
        Label lbl = new Label("Welcome to Diploma CSE", Label.CENTER);
        System.out.println("=== AWT Label Control ===");
        System.out.println("Text: " + lbl.getText() + " | Alignment: " + lbl.getAlignment());
    }
}
/* Expected Output:
=== AWT Label Control ===
Text: Welcome to Diploma CSE | Alignment: 1
*/
