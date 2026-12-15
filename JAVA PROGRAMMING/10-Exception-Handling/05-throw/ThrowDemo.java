// Purpose: Explicitly throw an IllegalArgumentException for invalid marks.
public class ThrowDemo {
    static void validateMarks(int marks) {
        if (marks < 0 || marks > 100) {
            throw new IllegalArgumentException("Marks must be 0..100");
        }
        System.out.println("Valid marks: " + marks);
    }

    public static void main(String[] args) {
        System.out.println("=== throw Keyword ===");
        try {
            validateMarks(110);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught thrown exception: " + e.getMessage());
        }
    }
}
/* Expected Output:
=== throw Keyword ===
Caught thrown exception: Marks must be 0..100
*/
