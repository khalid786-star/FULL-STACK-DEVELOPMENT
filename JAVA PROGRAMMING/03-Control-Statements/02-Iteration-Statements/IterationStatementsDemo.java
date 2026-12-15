// Purpose: Print factorial of 5 and a countdown using for and while loops.
public class IterationStatementsDemo {
    public static void main(String[] args) {
        int n = 5;
        int fact = 1;
        for (int i = 1; i <= n; i++) {
            fact *= i;
        }

        System.out.println("=== Iteration Statements ===");
        System.out.println("Factorial of 5 (for loop): " + fact);

        int count = 3;
        System.out.print("Countdown (while loop): ");
        while (count >= 1) {
            System.out.print(count + " ");
            count--;
        }
        System.out.println();
    }
}
/* Expected Output:
=== Iteration Statements ===
Factorial of 5 (for loop): 120
Countdown (while loop): 3 2 1
*/
