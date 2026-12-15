// Purpose: Define and call parameterized and non-void methods inside a class.
public class MethodsDemo {
    int add(int x, int y) {
        return x + y;
    }

    void printBanner(String course) {
        System.out.println("Course: " + course);
    }

    public static void main(String[] args) {
        MethodsDemo demo = new MethodsDemo();
        System.out.println("=== Java Methods ===");
        demo.printBanner("Diploma CSE");
        System.out.println("Sum (15 + 25): " + demo.add(15, 25));
    }
}
/* Expected Output:
=== Java Methods ===
Course: Diploma CSE
Sum (15 + 25): 40
*/
