// Purpose: Create custom RGB colors using java.awt.Color.
import java.awt.Color;

public class ColorClassDemo {
    public static void main(String[] args) {
        Color skyBlue = new Color(37, 99, 235);
        System.out.println("=== AWT Color Class ===");
        System.out.println("Custom Blue RGB -> R:" + skyBlue.getRed() + " G:" + skyBlue.getGreen() + " B:" + skyBlue.getBlue());
    }
}
/* Expected Output:
=== AWT Color Class ===
Custom Blue RGB -> R:37 G:99 B:235
*/
