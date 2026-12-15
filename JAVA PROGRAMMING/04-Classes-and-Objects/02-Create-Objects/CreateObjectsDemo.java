// Purpose: Create multiple Student objects with distinct field values.
public class CreateObjectsDemo {
    static class Student {
        int rollNo;
        String name;

        void display() {
            System.out.println("Roll No: " + rollNo + " | Name: " + name);
        }
    }

    public static void main(String[] args) {
        Student s1 = new Student();
        s1.rollNo = 101;
        s1.name = "Asha";

        Student s2 = new Student();
        s2.rollNo = 102;
        s2.name = "Ravi";

        System.out.println("=== Create Objects ===");
        s1.display();
        s2.display();
    }
}
/* Expected Output:
=== Create Objects ===
Roll No: 101 | Name: Asha
Roll No: 102 | Name: Ravi
*/
