// Purpose: Override Canvas.update(Graphics) to demonstrate custom repaint behavior.
import java.awt.Canvas;
import java.awt.Graphics;

public class UpdateMethodDemo extends Canvas {
    int frameCount = 0;

    @Override
    public void update(Graphics g) {
        frameCount++;
        paint(g);
    }

    @Override
    public void paint(Graphics g) {
        g.drawString("Frame #" + frameCount, 20, 30);
    }

    public static void main(String[] args) {
        System.out.println("=== Graphics update() Method ===");
        System.out.println("Custom update(Graphics) delegates cleanly to paint(Graphics).");
    }
}
/* Expected Output:
=== Graphics update() Method ===
Custom update(Graphics) delegates cleanly to paint(Graphics).
*/
