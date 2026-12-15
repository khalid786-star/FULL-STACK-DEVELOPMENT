// Purpose: Assemble a simple AWT GUI Panel with Label and Button components.
import java.awt.Button;
import java.awt.Label;
import java.awt.Panel;

public class GuiApplicationDemo {
    public static void main(String[] args) {
        Panel panel = new Panel();
        Label title = new Label("Student Registration");
        Button submit = new Button("Register");
        panel.add(title);
        panel.add(submit);

        System.out.println("=== AWT GUI Application ===");
        System.out.println("Panel component count: " + panel.getComponentCount());
        System.out.println("Components: [" + title.getText() + ", " + submit.getLabel() + "]");
    }
}
/* Expected Output:
=== AWT GUI Application ===
Panel component count: 2
Components: [Student Registration, Register]
*/
