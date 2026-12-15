// Purpose: Call a superclass constructor and method using super.
public class SuperKeywordDemo {
    static class Vehicle {
        String type;

        Vehicle(String type) {
            this.type = type;
        }

        void start() {
            System.out.println(type + " engine started");
        }
    }

    static class Bike extends Vehicle {
        Bike(String type) {
            super(type);
        }

        @Override
        void start() {
            super.start();
            System.out.println("Bike ready to ride");
        }
    }

    public static void main(String[] args) {
        Bike b = new Bike("Two-Wheeler");
        System.out.println("=== super Keyword ===");
        b.start();
    }
}
/* Expected Output:
=== super Keyword ===
Two-Wheeler engine started
Bike ready to ride
*/
