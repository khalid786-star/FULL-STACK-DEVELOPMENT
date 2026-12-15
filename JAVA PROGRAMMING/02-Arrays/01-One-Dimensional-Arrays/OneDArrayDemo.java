// Purpose: Store student marks in a 1D array and calculate total and highest mark.
public class OneDArrayDemo {
    public static void main(String[] args) {
        int[] marks = {76, 89, 94, 81, 70};
        int max = marks[0];
        int sum = 0;

        for (int m : marks) {
            sum += m;
            if (m > max) {
                max = m;
            }
        }

        System.out.println("=== One-Dimensional Array ===");
        System.out.println("Count: " + marks.length + " | Sum: " + sum + " | Highest: " + max);
    }
}
/* Expected Output:
=== One-Dimensional Array ===
Count: 5 | Sum: 410 | Highest: 94
*/
