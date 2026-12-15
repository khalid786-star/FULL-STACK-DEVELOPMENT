// Purpose: Demonstrate if-else and switch conditional statements in Java.
public class ConditionalStatementsDemo {
    public static void main(String[] args) {
        int number = 14;
        int day = 2;

        System.out.println("=== Conditional Statements ===");
        if (number % 2 == 0) {
            System.out.println(number + " is Even");
        } else {
            System.out.println(number + " is Odd");
        }

        switch (day) {
            case 1:
                System.out.println("Day 1: Monday");
                break;
            case 2:
                System.out.println("Day 2: Tuesday");
                break;
            default:
                System.out.println("Other day");
        }
    }
}
/* Expected Output:
=== Conditional Statements ===
14 is Even
Day 2: Tuesday
*/
