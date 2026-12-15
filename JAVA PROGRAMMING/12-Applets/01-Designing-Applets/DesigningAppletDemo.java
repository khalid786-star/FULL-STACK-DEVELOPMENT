// Purpose: Define an Applet class with init() and paint() lifecycle methods.
import java.applet.Applet;
import java.awt.Graphics;

@SuppressWarnings("removal")
public class DesigningAppletDemo extends Applet {
    String message = "Welcome to Java Applet";

    @Override
    public void init() {
        message = "Applet Initialized";
    }

    @Override
    public void paint(Graphics g) {
        g.drawString(message, 40, 60);
    }

    public static void main(String[] args) {
        System.out.println("=== Designing Applets ===");
        System.out.println("Applet class compiled cleanly with init() and paint(Graphics).");
    }
}
/* Expected Output:
=== Designing Applets ===
Applet class compiled cleanly with init() and paint(Graphics).
*/
