// Purpose: Show inner and outer try-catch error handling blocks.
public class NestedTryDemo {
    public static void main(String[] args) {
        System.out.println("=== Nested try Blocks ===");
        try {
            try {
                int x = 10 / 0;
                System.out.println(x);
            } catch (ArithmeticException e) {
                System.out.println("Inner try handled division by zero");
            }
            int[] arr = new int[2];
            arr[4] = 50;
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Outer try handled array out of bounds");
        }
    }
}
/* Expected Output:
=== Nested try Blocks ===
Inner try handled division by zero
Outer try handled array out of bounds
*/
