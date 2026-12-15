// Purpose: Register an ActionListener on an AWT Button event source.
import java.awt.Button;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class EventSourcesDemo {
    public static void main(String[] args) {
        Button submitBtn = new Button("Submit");
        submitBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("Action triggered by command: " + e.getActionCommand());
            }
        });

        System.out.println("=== Event Sources ===");
        System.out.println("ActionListeners registered on Button: " + submitBtn.getActionListeners().length);
    }
}
/* Expected Output:
=== Event Sources ===
ActionListeners registered on Button: 1
*/
