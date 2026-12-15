// Purpose: Read bytes sequentially using ByteArrayInputStream.
import java.io.ByteArrayInputStream;
import java.io.IOException;

public class ReadingDataStreamDemo {
    public static void main(String[] args) throws IOException {
        byte[] sample = "DiplomaCSE".getBytes();
        StringBuilder out = new StringBuilder();
        try (ByteArrayInputStream bais = new ByteArrayInputStream(sample)) {
            int ch;
            while ((ch = bais.read()) != -1) {
                out.append((char) ch);
            }
        }
        System.out.println("=== Reading Data Stream ===");
        System.out.println("Data read from stream: " + out.toString());
    }
}
/* Expected Output:
=== Reading Data Stream ===
Data read from stream: DiplomaCSE
*/
