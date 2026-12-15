// Purpose: Demonstrate handling StringIndexOutOfBoundsException and NumberFormatException.
public class BuiltInExceptionsDemo {
    public static void main(String[] args) {
        System.out.println("=== Built-in Exceptions ===");
        try {
            "Java".charAt(10);
        } catch (StringIndexOutOfBoundsException e) {
            System.out.println("Handled StringIndexOutOfBoundsException");
        }
    }
}
/* Expected Output:
=== Built-in Exceptions ===
Handled StringIndexOutOfBoundsException
*/
