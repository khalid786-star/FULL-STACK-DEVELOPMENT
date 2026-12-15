// Purpose: Demonstrate multilevel inheritance across three classes.
public class MultilevelInheritanceDemo {
    static class Grandparent {
        void showInstitute() {
            System.out.println("Institute: Polytechnic College");
        }
    }

    static class Parent extends Grandparent {
        void showDept() {
            System.out.println("Department: CSE");
        }
    }

    static class Child extends Parent {
        void showStudent() {
            System.out.println("Student: Rahul");
        }
    }

    public static void main(String[] args) {
        Child c = new Child();
        System.out.println("=== Multilevel Inheritance ===");
        c.showInstitute();
        c.showDept();
        c.showStudent();
    }
}
/* Expected Output:
=== Multilevel Inheritance ===
Institute: Polytechnic College
Department: CSE
Student: Rahul
*/
