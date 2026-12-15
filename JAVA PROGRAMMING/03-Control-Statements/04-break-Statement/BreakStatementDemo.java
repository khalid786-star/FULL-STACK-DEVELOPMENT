// Purpose: Terminate loop execution early when a target number is reached.
public class BreakStatementDemo {
    public static void main(String[] args) {
        System.out.println("=== break Statement ===");
        for (int i = 1; i <= 10; i++) {
            if (i == 4) {
                System.out.println("Stopping at i = " + i);
                break;
            }
            System.out.println("Value: " + i);
        }
    }
}
/* Expected Output:
=== break Statement ===
Value: 1
Value: 2
Value: 3
Stopping at i = 4
*/
