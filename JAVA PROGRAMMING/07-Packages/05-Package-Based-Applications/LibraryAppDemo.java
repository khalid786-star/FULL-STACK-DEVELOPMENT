// Purpose: Build a clean package-organized book checkout summary.
package college.app;

public class LibraryAppDemo {
    static String issueBook(String student, String bookTitle) {
        return "Issued '" + bookTitle + "' to " + student;
    }

    public static void main(String[] args) {
        System.out.println("=== Package-Based Application ===");
        System.out.println(issueBook("Meena", "Core Java"));
    }
}
/* Expected Output:
=== Package-Based Application ===
Issued 'Core Java' to Meena
*/
