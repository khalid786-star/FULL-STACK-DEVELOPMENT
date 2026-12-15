// Purpose: Write formatted characters to a byte stream using ByteArrayOutputStream.
import java.io.ByteArrayOutputStream;
import java.io.IOException;

public class WritingDataStreamDemo {
    public static void main(String[] args) throws IOException {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        baos.write("Java Streams Lab".getBytes());
        System.out.println("=== Writing Data Stream ===");
        System.out.println("Written string: " + baos.toString());
        System.out.println("Byte length: " + baos.size());
    }
}
/* Expected Output:
=== Writing Data Stream ===
Written string: Java Streams Lab
Byte length: 16
*/
