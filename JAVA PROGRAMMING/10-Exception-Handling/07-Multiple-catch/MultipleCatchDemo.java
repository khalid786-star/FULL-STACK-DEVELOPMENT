// Purpose: Handle multiple distinct exception types cleanly using multiple catch blocks.
public class MultipleCatchDemo {
    public static void main(String[] args) {
        System.out.println("=== Multiple catch Blocks ===");
        try {
            String s = null;
            System.out.println(s.length());
        } catch (ArithmeticException e) {
            System.out.println("Arithmetic error");
        } catch (NullPointerException e) {
            System.out.println("Caught NullPointerException cleanly.");
        }
    }
}
/* Expected Output:
=== Multiple catch Blocks ===
Caught NullPointerException cleanly.
*/
