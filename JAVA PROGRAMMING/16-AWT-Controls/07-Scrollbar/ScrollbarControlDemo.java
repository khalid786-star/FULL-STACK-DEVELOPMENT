// Purpose: Configure minimum, maximum, and initial value on an AWT Scrollbar.
import java.awt.Scrollbar;

public class ScrollbarControlDemo {
    public static void main(String[] args) {
        Scrollbar slider = new Scrollbar(Scrollbar.HORIZONTAL, 40, 10, 0, 110);
        System.out.println("=== AWT Scrollbar Control ===");
        System.out.println("Value: " + slider.getValue() + " | Min: " + slider.getMinimum() + " | Max: " + slider.getMaximum());
    }
}
/* Expected Output:
=== AWT Scrollbar Control ===
Value: 40 | Min: 0 | Max: 110
*/
