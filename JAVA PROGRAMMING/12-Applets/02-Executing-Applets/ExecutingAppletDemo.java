// Purpose: Demonstrate Applet parameter structure and lifecycle status summary.
import java.applet.Applet;
import java.awt.Graphics;

@SuppressWarnings("removal")
public class ExecutingAppletDemo extends Applet {
    // HTML Tag equivalent: <applet code="ExecutingAppletDemo.class" width="300" height="150"></applet>
    @Override
    public void paint(Graphics g) {
        g.drawString("Running Applet Window", 30, 50);
    }

    public static void main(String[] args) {
        System.out.println("=== Executing Applets ===");
        System.out.println("HTML host size: 300x150 | Class: ExecutingAppletDemo");
    }
}
/* Expected Output:
=== Executing Applets ===
HTML host size: 300x150 | Class: ExecutingAppletDemo
*/
