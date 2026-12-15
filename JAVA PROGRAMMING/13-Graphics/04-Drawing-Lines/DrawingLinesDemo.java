// Purpose: Draw straight lines using Graphics.drawLine(x1, y1, x2, y2).
import java.awt.Canvas;
import java.awt.Graphics;

public class DrawingLinesDemo extends Canvas {
    @Override
    public void paint(Graphics g) {
        g.drawLine(20, 30, 180, 30);
        g.drawLine(20, 30, 180, 120);
    }

    public static void main(String[] args) {
        System.out.println("=== Drawing Lines ===");
        System.out.println("Configured drawLine(20,30 -> 180,30) and diagonal (20,30 -> 180,120).");
    }
}
/* Expected Output:
=== Drawing Lines ===
Configured drawLine(20,30 -> 180,30) and diagonal (20,30 -> 180,120).
*/
