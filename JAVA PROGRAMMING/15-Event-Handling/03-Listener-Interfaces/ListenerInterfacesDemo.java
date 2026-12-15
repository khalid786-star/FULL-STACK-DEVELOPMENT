// Purpose: Implement ActionListener interface to process user click events.
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ListenerInterfacesDemo implements ActionListener {
    @Override
    public void actionPerformed(ActionEvent e) {
        System.out.println("Handled action: " + e.getActionCommand());
    }

    public static void main(String[] args) {
        ListenerInterfacesDemo listener = new ListenerInterfacesDemo();
        System.out.println("=== Listener Interfaces ===");
        listener.actionPerformed(new ActionEvent("ButtonSource", ActionEvent.ACTION_PERFORMED, "CALCULATE"));
    }
}
/* Expected Output:
=== Listener Interfaces ===
Handled action: CALCULATE
*/
