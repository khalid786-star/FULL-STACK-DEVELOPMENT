// Purpose: Read structured input lines using BufferedReader without blocking automation.
import java.io.BufferedReader;
import java.io.StringReader;
import java.io.IOException;

public class ConsoleInputDemo {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new StringReader("Asha\n4\n"));
        String name = reader.readLine();
        int semester = Integer.parseInt(reader.readLine());

        System.out.println("=== Console Input (BufferedReader) ===");
        System.out.println("Student Name: " + name + " | Semester: " + semester);
    }
}
/* Expected Output:
=== Console Input (BufferedReader) ===
Student Name: Asha | Semester: 4
*/
