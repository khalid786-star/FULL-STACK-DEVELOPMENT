// Purpose: Guarantee execution of cleanup code inside the finally block.
public class FinallyDemo {
    public static void main(String[] args) {
        System.out.println("=== finally Block ===");
        try {
            int value = Integer.parseInt("88");
            System.out.println("Parsed marks: " + value);
        } catch (NumberFormatException e) {
            System.out.println("Invalid number");
        } finally {
            System.out.println("Finally block executed!");
        }
    }
}
/* Expected Output:
=== finally Block ===
Parsed marks: 88
Finally block executed!
*/
