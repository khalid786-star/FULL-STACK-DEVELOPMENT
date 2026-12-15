// Purpose: Write student details to a temporary file using FileOutputStream.
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

public class FileOutputStreamDemo {
    public static void main(String[] args) throws IOException {
        File temp = File.createTempFile("fos_demo_", ".txt");
        try {
            byte[] payload = "Roll: 105, Name: Kiran".getBytes();
            try (FileOutputStream fos = new FileOutputStream(temp)) {
                fos.write(payload);
            }
            System.out.println("=== FileOutputStream ===");
            System.out.println("Wrote " + temp.length() + " bytes successfully.");
        } finally {
            temp.delete();
        }
    }
}
/* Expected Output:
=== FileOutputStream ===
Wrote 22 bytes successfully.
*/
