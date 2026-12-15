// Purpose: Override a parent method in a child class for runtime polymorphism.
public class MethodOverridingDemo {
    static class Bank {
        double interestRate() {
            return 4.0;
        }
    }

    static class SBI extends Bank {
        @Override
        double interestRate() {
            return 6.5;
        }
    }

    public static void main(String[] args) {
        Bank b = new SBI();
        System.out.println("=== Method Overriding ===");
        System.out.println("SBI Interest Rate: " + b.interestRate() + "%");
    }
}
/* Expected Output:
=== Method Overriding ===
SBI Interest Rate: 6.5%
*/
