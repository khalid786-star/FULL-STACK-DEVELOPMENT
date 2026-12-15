// Purpose: Handle checked IOException cleanly with try-catch.
import java.io.FileReader;
import java.io.IOException;

public class CheckedExceptionDemo {
    public static void main(String[] args) {
        System.out.println("=== Checked Exceptions (IOException) ===");
        try {
            new FileReader("non_existent_sample_file.txt").close();
        } catch (IOException e) {
            System.out.println("Handled checked IOException: " + e.getClass().getSimpleName());
        }
    }
}
/* Expected Output:
=== Checked Exceptions (IOException) ===
Handled checked IOException: FileNotFoundException
*/
