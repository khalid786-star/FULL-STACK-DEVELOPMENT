// Purpose: Declare a checked exception propagation signature using throws.
public class ThrowsDemo {
    static int parsePositive(String text) throws NumberFormatException {
        return Integer.parseInt(text);
    }

    public static void main(String[] args) {
        System.out.println("=== throws Keyword ===");
        try {
            parsePositive("XYZ");
        } catch (NumberFormatException e) {
            System.out.println("Handled propagated exception: NumberFormatException");
        }
    }
}
/* Expected Output:
=== throws Keyword ===
Handled propagated exception: NumberFormatException
*/
