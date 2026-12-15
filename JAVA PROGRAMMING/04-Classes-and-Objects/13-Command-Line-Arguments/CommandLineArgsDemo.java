// Purpose: Read command-line arguments from args[] with safe fallback values.
public class CommandLineArgsDemo {
    public static void main(String[] args) {
        String name = (args.length >= 1) ? args[0] : "Khalid";
        String branch = (args.length >= 2) ? args[1] : "CSE";

        System.out.println("=== Command Line Arguments ===");
        System.out.println("Args received: " + args.length);
        System.out.println("Name: " + name + " | Branch: " + branch);
    }
}
/* Expected Output (without CLI args):
=== Command Line Arguments ===
Args received: 0
Name: Khalid | Branch: CSE
*/
