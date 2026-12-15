// Purpose: Initialize object data using a parameterized constructor.
public class ConstructorsDemo {
    String name;
    int marks;

    ConstructorsDemo(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    public static void main(String[] args) {
        ConstructorsDemo student = new ConstructorsDemo("Priya", 92);
        System.out.println("=== Constructors ===");
        System.out.println("Student: " + student.name + " | Marks: " + student.marks);
    }
}
/* Expected Output:
=== Constructors ===
Student: Priya | Marks: 92
*/
