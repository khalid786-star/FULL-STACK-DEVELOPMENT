// Purpose: Define multiple constructors with different parameter lists.
public class ConstructorOverloadingDemo {
    String item;
    int quantity;

    ConstructorOverloadingDemo() {
        this.item = "Notebook";
        this.quantity = 1;
    }

    ConstructorOverloadingDemo(String item, int quantity) {
        this.item = item;
        this.quantity = quantity;
    }

    void show() {
        System.out.println("Item: " + item + " | Quantity: " + quantity);
    }

    public static void main(String[] args) {
        ConstructorOverloadingDemo d1 = new ConstructorOverloadingDemo();
        ConstructorOverloadingDemo d2 = new ConstructorOverloadingDemo("Pen Pack", 5);
        System.out.println("=== Constructor Overloading ===");
        d1.show();
        d2.show();
    }
}
/* Expected Output:
=== Constructor Overloading ===
Item: Notebook | Quantity: 1
Item: Pen Pack | Quantity: 5
*/
