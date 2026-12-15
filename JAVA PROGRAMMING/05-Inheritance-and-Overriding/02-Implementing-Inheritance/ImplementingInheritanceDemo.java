// Purpose: Reuse parent calculation logic inside a child class using extends.
public class ImplementingInheritanceDemo {
    static class Employee {
        double salary = 25000;
    }

    static class Developer extends Employee {
        double bonus = 5000;

        double totalPay() {
            return salary + bonus;
        }
    }

    public static void main(String[] args) {
        Developer dev = new Developer();
        System.out.println("=== Implementing Inheritance ===");
        System.out.println("Base: " + dev.salary + " | Bonus: " + dev.bonus + " | Total: " + dev.totalPay());
    }
}
/* Expected Output:
=== Implementing Inheritance ===
Base: 25000.0 | Bonus: 5000.0 | Total: 30000.0
*/
