// Purpose: Define a clean interface contract with a constant and abstract method.
public class DefiningInterfacesDemo {
    interface Printable {
        String HEADER = "=== Report ===";
        void printData();
    }

    static class Notice implements Printable {
        @Override
        public void printData() {
            System.out.println(HEADER);
            System.out.println("Interface contract defined and implemented cleanly.");
        }
    }

    public static void main(String[] args) {
        Printable p = new Notice();
        p.printData();
    }
}
/* Expected Output:
=== Report ===
Interface contract defined and implemented cleanly.
*/
