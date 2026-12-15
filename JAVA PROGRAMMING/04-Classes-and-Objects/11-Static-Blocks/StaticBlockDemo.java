// Purpose: Show that static blocks run once when the class loads before main().
public class StaticBlockDemo {
    static String appMode;

    static {
        appMode = "Initialized in static block";
        System.out.println("Static block executed before main()");
    }

    public static void main(String[] args) {
        System.out.println("=== Static Block Demo ===");
        System.out.println("appMode = " + appMode);
    }
}
/* Expected Output:
Static block executed before main()
=== Static Block Demo ===
appMode = Initialized in static block
*/
