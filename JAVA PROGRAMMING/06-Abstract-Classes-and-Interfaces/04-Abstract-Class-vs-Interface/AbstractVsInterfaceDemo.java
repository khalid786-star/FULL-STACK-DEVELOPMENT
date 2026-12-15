// Purpose: Combine an abstract base class with an interface capability.
public class AbstractVsInterfaceDemo {
    static abstract class Machine {
        String brand;

        Machine(String brand) {
            this.brand = brand;
        }

        abstract void operate();
    }

    interface Connectable {
        void connectWifi();
    }

    static class SmartPrinter extends Machine implements Connectable {
        SmartPrinter(String brand) {
            super(brand);
        }

        @Override
        public void operate() {
            System.out.println(brand + " printer printing document.");
        }

        @Override
        public void connectWifi() {
            System.out.println(brand + " connected to college Wi-Fi.");
        }
    }

    public static void main(String[] args) {
        SmartPrinter sp = new SmartPrinter("HP");
        System.out.println("=== Abstract Class vs Interface ===");
        sp.connectWifi();
        sp.operate();
    }
}
/* Expected Output:
=== Abstract Class vs Interface ===
HP connected to college Wi-Fi.
HP printer printing document.
*/
