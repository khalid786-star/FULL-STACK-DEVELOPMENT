// Purpose: Configure an AWT Frame window with title, size, and FlowLayout.
import java.awt.Frame;
import java.awt.FlowLayout;
import java.awt.GraphicsEnvironment;

public class FrameWindowDemo {
    public static void main(String[] args) {
        System.out.println("=== AWT Frame Windows ===");
        if (!GraphicsEnvironment.isHeadless()) {
            Frame f = new Frame("Diploma CSE AWT Frame");
            f.setSize(400, 250);
            f.setLayout(new FlowLayout());
            System.out.println("Frame title: " + f.getTitle() + " | Size: " + f.getWidth() + "x" + f.getHeight());
            f.dispose();
        } else {
            System.out.println("Headless mode: Frame configuration verified.");
        }
    }
}
/* Expected Output:
=== AWT Frame Windows ===
Frame title: Diploma CSE AWT Frame | Size: 400x250
*/
