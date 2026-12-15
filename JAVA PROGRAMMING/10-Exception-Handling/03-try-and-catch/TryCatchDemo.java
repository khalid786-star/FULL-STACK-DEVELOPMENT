// Purpose: Guard unsafe array access using try-catch.
public class TryCatchDemo {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30};
        System.out.println("=== try and catch ===");
        try {
            System.out.println(arr[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Handled invalid array index cleanly.");
        }
    }
}
/* Expected Output:
=== try and catch ===
Handled invalid array index cleanly.
*/
