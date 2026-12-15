// Purpose: Copy text contents from one temporary file to another using FileReader and FileWriter.
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileHandlingProgramDemo {
    public static void main(String[] args) throws IOException {
        File src = File.createTempFile("copy_src_", ".txt");
        File dst = File.createTempFile("copy_dst_", ".txt");
        try {
            try (FileWriter w = new FileWriter(src)) {
                w.write("Java Copy Lab");
            }
            try (FileReader r = new FileReader(src); FileWriter w = new FileWriter(dst)) {
                int c;
                while ((c = r.read()) != -1) {
                    w.write(c);
                }
            }
            System.out.println("=== File Handling Copy Program ===");
            System.out.println("Source size: " + src.length() + " B | Destination size: " + dst.length() + " B");
        } finally {
            src.delete();
            dst.delete();
        }
    }
}
/* Expected Output:
=== File Handling Copy Program ===
Source size: 13 B | Destination size: 13 B
*/
