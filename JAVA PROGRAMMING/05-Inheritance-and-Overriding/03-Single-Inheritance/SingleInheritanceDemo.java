// Purpose: Demonstrate single-level inheritance from Animal to Dog.
public class SingleInheritanceDemo {
    static class Animal {
        void eat() {
            System.out.println("Animal eats food");
        }
    }

    static class Dog extends Animal {
        void bark() {
            System.out.println("Dog barks");
        }
    }

    public static void main(String[] args) {
        Dog d = new Dog();
        System.out.println("=== Single Inheritance ===");
        d.eat();
        d.bark();
    }
}
/* Expected Output:
=== Single Inheritance ===
Animal eats food
Dog barks
*/
