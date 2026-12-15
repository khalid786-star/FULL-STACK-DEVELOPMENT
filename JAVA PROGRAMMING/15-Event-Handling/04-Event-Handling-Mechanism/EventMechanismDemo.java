// Purpose: Demonstrate the Delegation Event Model (Source -> Event -> Listener).
import java.awt.Button;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class EventMechanismDemo {
    public static void main(String[] args) {
        Button btn = new Button("Click");
        ActionListener handler = e -> System.out.println("Listener processed: " + e.getActionCommand());
        btn.addActionListener(handler);

        System.out.println("=== Delegation Event Handling Mechanism ===");
        handler.actionPerformed(new ActionEvent(btn, ActionEvent.ACTION_PERFORMED, btn.getLabel()));
    }
}
/* Expected Output:
=== Delegation Event Handling Mechanism ===
Listener processed: Click
*/
