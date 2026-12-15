// Purpose: Show block-level and method-level variable scope in Java.
public class ScopeLifetimeDemo {
    public static void main(String[] args) {
        int outerValue = 10;
        System.out.println("=== Variable Scope & Lifetime ===");
        System.out.println("Outer variable before block: " + outerValue);

        if (outerValue > 5) {
            int innerValue = 25; // Exists only inside this if-block
            System.out.println("Inner block variable: " + innerValue);
            outerValue += innerValue;
        }

        System.out.println("Outer variable after block: " + outerValue);
    }
}
/* Expected Output:
=== Variable Scope & Lifetime ===
Outer variable before block: 10
Inner block variable: 25
Outer variable after block: 35
*/
