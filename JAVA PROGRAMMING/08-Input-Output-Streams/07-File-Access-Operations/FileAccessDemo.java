// Purpose: Inspect file metadata flags (exists, canRead, canWrite, length) using File.
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class FileAccessDemo {
    public static void main(String[] args) throws IOException {
        File temp = File.createTempFile("access_demo_", ".txt");
        try {
            try (FileWriter fw = new FileWriter(temp)) {
                fw.write("Diploma File Access");
            }
            System.out.println("=== File Access Operations ===");
            System.out.println("Exists: " + temp.exists() + " | Readable: " + temp.canRead() + " | Writable: " + temp.canWrite());
            System.out.println("Size (bytes): " + temp.length());
        } finally {
            temp.delete();
        }
    }
}
/* Expected Output:
=== File Access Operations ===
Exists: true | Readable: true | Writable: true
Size (bytes): 19
*/
