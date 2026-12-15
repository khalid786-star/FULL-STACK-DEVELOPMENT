// Purpose: Implement multiple interfaces in one Java class cleanly.
public class ImplementingInterfacesDemo {
    interface Academic {
        int academicScore();
    }

    interface Sports {
        int sportsScore();
    }

    static class StudentResult implements Academic, Sports {
        @Override
        public int academicScore() {
            return 84;
        }

        @Override
        public int sportsScore() {
            return 10;
        }
    }

    public static void main(String[] args) {
        StudentResult res = new StudentResult();
        int total = res.academicScore() + res.sportsScore();
        System.out.println("=== Implementing Multiple Interfaces ===");
        System.out.println("Academic: " + res.academicScore() + " + Sports: " + res.sportsScore() + " = " + total);
    }
}
/* Expected Output:
=== Implementing Multiple Interfaces ===
Academic: 84 + Sports: 10 = 94
*/
