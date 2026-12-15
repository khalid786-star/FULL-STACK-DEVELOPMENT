// Purpose: Demonstrate narrowing (explicit) type casting from double to int.
public class TypeCastingDemo {
    public static void main(String[] args) {
        double originalPrice = 249.85;
        int roundedDownPrice = (int) originalPrice;

        System.out.println("=== Explicit Type Casting (Narrowing) ===");
        System.out.println("Original double value: " + originalPrice);
        System.out.println("Cast to int value: " + roundedDownPrice);
    }
}
/* Expected Output:
=== Explicit Type Casting (Narrowing) ===
Original double value: 249.85
Cast to int value: 249
*/
