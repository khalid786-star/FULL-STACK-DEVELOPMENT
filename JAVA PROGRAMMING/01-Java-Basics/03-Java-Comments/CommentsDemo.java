// Purpose: Demonstrate single-line, multi-line, and documentation comments in Java.
public class CommentsDemo {
    public static void main(String[] args) {
        // Single-line comment: declare two marks
        int theory = 70;
        /* Multi-line comment:
           Add lab marks to theory marks */
        int lab = 24;
        int total = theory + lab;

        System.out.println("=== Java Comments Demo ===");
        System.out.println("Theory: " + theory + ", Lab: " + lab + ", Total: " + total);
    }
}
/* Expected Output:
=== Java Comments Demo ===
Theory: 70, Lab: 24, Total: 94
*/
