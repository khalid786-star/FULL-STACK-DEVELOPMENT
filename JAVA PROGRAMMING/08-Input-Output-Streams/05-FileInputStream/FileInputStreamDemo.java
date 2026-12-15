// Purpose: Write sample bytes to a temporary file and read them back with FileInputStream.
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class FileInputStreamDemo {
    public static void main(String[] args) throws IOException {
        File temp = File.createTempFile("fis_demo_", ".txt");
        try {
            try (FileOutputStream fos = new FileOutputStream(temp)) {
                fos.write("Hello FileInputStream".getBytes());
            }
            StringBuilder sb = new StringBuilder();
            try (FileInputStream fis = new FileInputStream(temp)) {
                int b;
                while ((b = fis.read()) != -1) {
                    sb.append((char) b);
                }
            }
            System.out.println("=== FileInputStream ===");
            System.out.println("Read bytes text: " + sb.toString());
        } finally {
            temp.delete();
        }
    }
}
/* Expected Output:
=== FileInputStream ===
Read bytes text: Hello FileInputStream
*/
