// Purpose: Demonstrate return and labeled/unlabeled jump control inside loops.
public class JumpStatementsDemo {
    public static int findFirstMultipleOf7(int[] arr) {
        for (int num : arr) {
            if (num % 7 == 0) {
                return num;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] values = {10, 15, 21, 28};
        System.out.println("=== Jump Statements ===");
        System.out.println("First multiple of 7: " + findFirstMultipleOf7(values));
    }
}
/* Expected Output:
=== Jump Statements ===
First multiple of 7: 21
*/
