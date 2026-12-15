// Purpose: Demonstrate widening (automatic) type conversion in Java.
public class TypeConversionDemo {
    public static void main(String[] args) {
        int intValue = 45;
        long longValue = intValue;
        double doubleValue = longValue;

        System.out.println("=== Automatic Type Conversion (Widening) ===");
        System.out.println("int value: " + intValue);
        System.out.println("Converted to long: " + longValue);
        System.out.println("Converted to double: " + doubleValue);
    }
}
/* Expected Output:
=== Automatic Type Conversion (Widening) ===
int value: 45
Converted to long: 45
Converted to double: 45.0
*/
