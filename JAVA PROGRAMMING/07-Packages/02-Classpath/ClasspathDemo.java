// Purpose: Verify runtime classpath location and package execution.
package college.classpath;

public class ClasspathDemo {
    public static void main(String[] args) {
        String cp = System.getProperty("java.class.path");
        System.out.println("=== Classpath Demo ===");
        System.out.println("Class executed from package: college.classpath");
        System.out.println("Classpath configured? " + (cp != null && !cp.isEmpty()));
    }
}
/* Expected Output:
=== Classpath Demo ===
Class executed from package: college.classpath
Classpath configured? true
*/
