// Purpose: Demonstrate parent (superclass) and child (subclass) relationship.
public class SuperSubClassDemo {
    static class Person {
        String name = "Asha";
    }

    static class Student extends Person {
        int rollNo = 101;
    }

    public static void main(String[] args) {
        Student s = new Student();
        System.out.println("=== Superclass and Subclass ===");
        System.out.println("Inherited Name: " + s.name + " | Subclass Roll No: " + s.rollNo);
    }
}
/* Expected Output:
=== Superclass and Subclass ===
Inherited Name: Asha | Subclass Roll No: 101
*/
