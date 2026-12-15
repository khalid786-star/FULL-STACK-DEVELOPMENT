// Purpose: Call a static utility method directly via the class name.
public class StaticMethodsDemo {
    static int cube(int n) {
        return n * n * n;
    }

    public static void main(String[] args) {
        System.out.println("=== Static Methods ===");
        System.out.println("Cube of 3: " + StaticMethodsDemo.cube(3));
        System.out.println("Cube of 4: " + StaticMethodsDemo.cube(4));
    }
}
/* Expected Output:
=== Static Methods ===
Cube of 3: 27
Cube of 4: 64
*/
