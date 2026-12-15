// Purpose: Declare, initialize, and update local and instance variables in Java.
public class VariablesDemo {
    String collegeName = "Govt Polytechnic";

    public static void main(String[] args) {
        VariablesDemo info = new VariablesDemo();
        String studentName = "Khalid";
        int semester = 4;
        semester = 5; // Updated variable value

        System.out.println("=== Java Variables ===");
        System.out.println("College: " + info.collegeName);
        System.out.println("Student: " + studentName + " | Updated Semester: " + semester);
    }
}
/* Expected Output:
=== Java Variables ===
College: Govt Polytechnic
Student: Khalid | Updated Semester: 5
*/
