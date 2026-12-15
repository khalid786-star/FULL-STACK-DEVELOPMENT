// Purpose: Share a static counter across all objects of a class.
public class StaticVariablesDemo {
    static int studentCount = 0;
    String name;

    StaticVariablesDemo(String name) {
        this.name = name;
        studentCount++;
    }

    public static void main(String[] args) {
        new StaticVariablesDemo("Kiran");
        new StaticVariablesDemo("Divya");
        System.out.println("=== Static Variables ===");
        System.out.println("Total students created (shared static count): " + studentCount);
    }
}
/* Expected Output:
=== Static Variables ===
Total students created (shared static count): 2
*/
