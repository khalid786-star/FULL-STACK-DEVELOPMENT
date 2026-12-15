// Purpose: Draw circles and ovals using equal width/height drawOval().
import java.awt.Canvas;
import java.awt.Graphics;

public class DrawingCirclesDemo extends Canvas {
    @Override
    public void paint(Graphics g) {
        g.drawOval(40, 40, 100, 100); // Equal width & height = Circle
    }

    public static void main(String[] args) {
        System.out.println("=== Drawing Circles ===");
        System.out.println("Circle drawn via drawOval(40, 40, 100, 100) -> Diameter = 100");
    }
}
/* Expected Output:
=== Drawing Circles ===
Circle drawn via drawOval(40, 40, 100, 100) -> Diameter = 100
*/
