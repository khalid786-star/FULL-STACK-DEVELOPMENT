// Purpose: Draw outlined and filled rectangles with Graphics.
import java.awt.Canvas;
import java.awt.Graphics;

public class DrawingRectanglesDemo extends Canvas {
    @Override
    public void paint(Graphics g) {
        g.drawRect(20, 20, 120, 60);
        g.fillRect(160, 20, 120, 60);
    }

    public static void main(String[] args) {
        System.out.println("=== Drawing Rectangles ===");
        System.out.println("Outlined rect: (20,20,120x60) | Filled rect: (160,20,120x60)");
    }
}
/* Expected Output:
=== Drawing Rectangles ===
Outlined rect: (20,20,120x60) | Filled rect: (160,20,120x60)
*/
