// Purpose: Configure typography attributes using java.awt.Font.
import java.awt.Font;

public class FontClassDemo {
    public static void main(String[] args) {
        Font headingFont = new Font("SansSerif", Font.BOLD, 18);
        System.out.println("=== AWT Font Class ===");
        System.out.println("Family: " + headingFont.getFamily() + " | Bold: " + headingFont.isBold() + " | Size: " + headingFont.getSize());
    }
}
/* Expected Output:
=== AWT Font Class ===
Family: SansSerif | Bold: true | Size: 18
*/
