// Purpose: Compare String methods and mutable StringBuilder operations.
public class StringClassesDemo {
    public static void main(String[] args) {
        String course = "Diploma CSE";
        StringBuilder sb = new StringBuilder("Java");
        sb.append(" Programming");

        System.out.println("=== String & StringBuilder Classes ===");
        System.out.println("Uppercase: " + course.toUpperCase() + " | Length: " + course.length());
        System.out.println("StringBuilder result: " + sb.toString());
    }
}
/* Expected Output:
=== String & StringBuilder Classes ===
Uppercase: DIPLOMA CSE | Length: 11
StringBuilder result: Java Programming
*/
