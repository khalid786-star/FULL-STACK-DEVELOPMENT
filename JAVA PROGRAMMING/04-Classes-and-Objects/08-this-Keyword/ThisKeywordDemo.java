// Purpose: Disambiguate instance variables from parameters using this.
public class ThisKeywordDemo {
    int id;
    String department;

    ThisKeywordDemo(int id, String department) {
        this.id = id;
        this.department = department;
    }

    void show() {
        System.out.println("ID: " + this.id + " | Department: " + this.department);
    }

    public static void main(String[] args) {
        ThisKeywordDemo obj = new ThisKeywordDemo(60, "CSE");
        System.out.println("=== this Keyword ===");
        obj.show();
    }
}
/* Expected Output:
=== this Keyword ===
ID: 60 | Department: CSE
*/
