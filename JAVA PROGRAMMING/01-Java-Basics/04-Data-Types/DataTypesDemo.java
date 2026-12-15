// Purpose: Show Java primitive data types and print sample values.
public class DataTypesDemo {
    public static void main(String[] args) {
        byte sem = 4;
        short year = 2026;
        int rollNo = 101;
        long regNo = 240180060L;
        float percentage = 87.5f;
        double cgpa = 8.95;
        char grade = 'A';
        boolean regular = true;

        System.out.println("=== Java Primitive Data Types ===");
        System.out.println("Semester (byte): " + sem + ", Year (short): " + year);
        System.out.println("Roll No (int): " + rollNo + ", Reg No (long): " + regNo);
        System.out.println("Percentage (float): " + percentage + ", CGPA (double): " + cgpa);
        System.out.println("Grade (char): " + grade + ", Regular (boolean): " + regular);
    }
}
/* Expected Output:
=== Java Primitive Data Types ===
Semester (byte): 4, Year (short): 2026
Roll No (int): 101, Reg No (long): 240180060
Percentage (float): 87.5, CGPA (double): 8.95
Grade (char): A, Regular (boolean): true
*/
