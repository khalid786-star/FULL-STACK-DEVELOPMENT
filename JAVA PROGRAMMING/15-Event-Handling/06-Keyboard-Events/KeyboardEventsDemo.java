// Purpose: Handle keyboard key presses using KeyAdapter and KeyEvent.
import java.awt.TextField;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class KeyboardEventsDemo {
    public static void main(String[] args) {
        TextField tf = new TextField();
        KeyAdapter keyHandler = new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                System.out.println("Key typed character: " + e.getKeyChar());
            }
        };
        tf.addKeyListener(keyHandler);

        System.out.println("=== Keyboard Events ===");
        keyHandler.keyTyped(new KeyEvent(tf, KeyEvent.KEY_TYPED, 0, 0, KeyEvent.VK_UNDEFINED, 'A'));
    }
}
/* Expected Output:
=== Keyboard Events ===
Key typed character: A
*/
