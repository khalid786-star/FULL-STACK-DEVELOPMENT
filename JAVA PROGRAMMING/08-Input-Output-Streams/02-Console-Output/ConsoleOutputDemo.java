// Purpose: Format structured console output with print(), println(), and printf().
public class ConsoleOutputDemo {
    public static void main(String[] args) {
        String subject = "Java";
        int marks = 89;
        System.out.println("=== Console Output (printf & println) ===");
        System.out.printf("Subject: %-6s | Score: %d / 100%n", subject, marks);
    }
}
/* Expected Output:
=== Console Output (printf & println) ===
Subject: Java   | Score: 89 / 100
*/
