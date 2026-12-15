// Purpose: Subclass Canvas to demonstrate Graphics drawString() usage cleanly.
import java.awt.Canvas;
import java.awt.Graphics;

public class GraphicsClassDemo extends Canvas {
    @Override
    public void paint(Graphics g) {
        g.drawString("Graphics Class Demo", 20, 40);
    }

    public static void main(String[] args) {
        GraphicsClassDemo canvas = new GraphicsClassDemo();
        canvas.setSize(300, 200);
        System.out.println("=== Graphics Class ===");
        System.out.println("Canvas size configured: " + canvas.getWidth() + "x" + canvas.getHeight());
    }
}
/* Expected Output:
=== Graphics Class ===
Canvas size configured: 300x200
*/
