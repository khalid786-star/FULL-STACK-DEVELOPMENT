// Purpose: Define an abstract Shape class and implement its abstract area() method.
public class AbstractClassDemo {
    static abstract class Shape {
        abstract double area();
    }

    static class Circle extends Shape {
        double radius;

        Circle(double r) {
            this.radius = r;
        }

        @Override
        double area() {
            return Math.round(Math.PI * radius * radius * 100.0) / 100.0;
        }
    }

    public static void main(String[] args) {
        Shape s = new Circle(7);
        System.out.println("=== Abstract Class ===");
        System.out.println("Circle area (r=7): " + s.area());
    }
}
/* Expected Output:
=== Abstract Class ===
Circle area (r=7): 153.94
*/
