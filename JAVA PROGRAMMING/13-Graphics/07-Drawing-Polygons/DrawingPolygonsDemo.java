// Purpose: Draw a triangle polygon using x/y coordinate arrays.
import java.awt.Canvas;
import java.awt.Graphics;

public class DrawingPolygonsDemo extends Canvas {
    @Override
    public void paint(Graphics g) {
        int[] xPoints = {100, 50, 150};
        int[] yPoints = {30, 120, 120};
        g.drawPolygon(xPoints, yPoints, 3);
    }

    public static void main(String[] args) {
        System.out.println("=== Drawing Polygons ===");
        System.out.println("3-vertex Triangle Polygon vertices: (100,30), (50,120), (150,120)");
    }
}
/* Expected Output:
=== Drawing Polygons ===
3-vertex Triangle Polygon vertices: (100,30), (50,120), (150,120)
*/
