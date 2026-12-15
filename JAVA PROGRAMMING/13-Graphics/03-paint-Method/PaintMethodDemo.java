// Purpose: Override paint(Graphics) inside a Panel component.
import java.awt.Graphics;
import java.awt.Panel;

public class PaintMethodDemo extends Panel {
    @Override
    public void paint(Graphics g) {
        super.paint(g);
        g.drawString("Painted by paint(Graphics)", 25, 50);
    }

    public static void main(String[] args) {
        System.out.println("=== Graphics paint() Method ===");
        System.out.println("paint(Graphics) method defined cleanly on Panel.");
    }
}
/* Expected Output:
=== Graphics paint() Method ===
paint(Graphics) method defined cleanly on Panel.
*/
