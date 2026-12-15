// Purpose: Allocate objects and arrays dynamically on the heap using the new operator.
public class NewOperatorDemo {
    static class Box {
        int side = 4;
    }

    public static void main(String[] args) {
        Box b = new Box();
        int[] scores = new int[3];
        scores[0] = 80;
        scores[1] = 85;
        scores[2] = 90;

        System.out.println("=== new Operator ===");
        System.out.println("Box side allocated via new: " + b.side);
        System.out.println("Array allocated via new -> length: " + scores.length + ", scores[1]: " + scores[1]);
    }
}
/* Expected Output:
=== new Operator ===
Box side allocated via new: 4
Array allocated via new -> length: 3, scores[1]: 85
*/
