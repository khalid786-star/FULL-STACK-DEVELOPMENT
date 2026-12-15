// Purpose: Handle mouse clicks using MouseAdapter and MouseEvent.
import java.awt.Panel;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class MouseEventsDemo {
    public static void main(String[] args) {
        Panel canvas = new Panel();
        MouseAdapter adapter = new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                System.out.println("Mouse clicked at (" + e.getX() + ", " + e.getY() + ")");
            }
        };
        canvas.addMouseListener(adapter);

        System.out.println("=== Mouse Events ===");
        adapter.mouseClicked(new MouseEvent(canvas, MouseEvent.MOUSE_CLICKED, 0, 0, 120, 85, 1, false));
    }
}
/* Expected Output:
=== Mouse Events ===
Mouse clicked at (120, 85)
*/
