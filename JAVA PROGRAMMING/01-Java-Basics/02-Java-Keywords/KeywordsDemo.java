// Purpose: Demonstrate reserved Java keywords such as final, static, boolean, and return.
public class KeywordsDemo {
    static final int PASS_MARKS = 35;

    public static boolean checkResult(int marks) {
        return marks >= PASS_MARKS;
    }

    public static void main(String[] args) {
        int studentMarks = 74;
        boolean passed = checkResult(studentMarks);
        System.out.println("=== Java Keywords Demo ===");
        System.out.println("Pass Mark Constant (final static): " + PASS_MARKS);
        System.out.println("Marks: " + studentMarks + " | Passed: " + passed);
    }
}
/* Expected Output:
=== Java Keywords Demo ===
Pass Mark Constant (final static): 35
Marks: 74 | Passed: true
*/
