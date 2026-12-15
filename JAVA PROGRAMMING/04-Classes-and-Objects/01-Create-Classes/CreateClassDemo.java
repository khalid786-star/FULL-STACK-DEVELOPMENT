// Purpose: Define a Book class with fields and a display method.
public class CreateClassDemo {
    static class Book {
        String title = "Java Programming";
        int pages = 350;

        void showBook() {
            System.out.println("Book: " + title + " (" + pages + " pages)");
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Create Classes ===");
        Book b = new Book();
        b.showBook();
    }
}
/* Expected Output:
=== Create Classes ===
Book: Java Programming (350 pages)
*/
