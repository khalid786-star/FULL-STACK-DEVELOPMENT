// Purpose: Handle an unchecked ArithmeticException caused by dividing by zero.
public class UncheckedExceptionDemo {
    public static void main(String[] args) {
        System.out.println("=== Unchecked Exceptions ===");
        try {
            int ans = 100 / 0;
            System.out.println(ans);
        } catch (ArithmeticException e) {
            System.out.println("Caught unchecked ArithmeticException: " + e.getMessage());
        }
    }
}
/* Expected Output:
=== Unchecked Exceptions ===
Caught unchecked ArithmeticException: / by zero
*/
