// Purpose: Skip printing the number 3 inside a loop using continue.
public class ContinueStatementDemo {
    public static void main(String[] args) {
        System.out.println("=== continue Statement (1 to 5, skip 3) ===");
        for (int i = 1; i <= 5; i++) {
            if (i == 3) {
                continue;
            }
            System.out.println("Number: " + i);
        }
    }
}
/* Expected Output:
=== continue Statement (1 to 5, skip 3) ===
Number: 1
Number: 2
Number: 4
Number: 5
*/
