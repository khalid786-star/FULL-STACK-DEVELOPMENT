// Purpose: Import classes from standard Java packages (java.util and java.time).
package college.imports;

import java.util.ArrayList;
import java.time.LocalDate;

public class ImportPackageDemo {
    public static void main(String[] args) {
        ArrayList<String> topics = new ArrayList<>();
        topics.add("Packages");
        topics.add("Collections");

        System.out.println("=== Importing Packages ===");
        System.out.println("Imported ArrayList: " + topics);
        System.out.println("Imported LocalDate available: " + (LocalDate.now() != null));
    }
}
/* Expected Output:
=== Importing Packages ===
Imported ArrayList: [Packages, Collections]
Imported LocalDate available: true
*/
