// Purpose: Create and inspect an ActionEvent object from AWT event classes.
import java.awt.Button;
import java.awt.event.ActionEvent;

public class EventClassesDemo {
    public static void main(String[] args) {
        Button source = new Button("Save");
        ActionEvent evt = new ActionEvent(source, ActionEvent.ACTION_PERFORMED, "SAVE_RECORD");

        System.out.println("=== Event Classes ===");
        System.out.println("Event Command: " + evt.getActionCommand() + " | ID: " + evt.getID());
    }
}
/* Expected Output:
=== Event Classes ===
Event Command: SAVE_RECORD | ID: 1001
*/
