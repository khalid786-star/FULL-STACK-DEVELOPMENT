// Purpose: Overload a calculateArea() method for square and rectangle.
public class MethodOverloadingDemo {
    static int calculateArea(int side) {
        return side * side;
    }

    static int calculateArea(int length, int width) {
        return length * width;
    }

    public static void main(String[] args) {
        System.out.println("=== Method Overloading ===");
        System.out.println("Square area (side 5): " + calculateArea(5));
        System.out.println("Rectangle area (8 x 4): " + calculateArea(8, 4));
    }
}
/* Expected Output:
=== Method Overloading ===
Square area (side 5): 25
Rectangle area (8 x 4): 32
*/
