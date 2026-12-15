// Purpose: Create and run a single thread by extending Thread.
public class SingleThreadDemo extends Thread {
    @Override
    public void run() {
        System.out.println("Worker thread running: " + getName());
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== Create Single Thread ===");
        SingleThreadDemo t = new SingleThreadDemo();
        t.setName("DiplomaWorker");
        t.start();
        t.join();
    }
}
/* Expected Output:
=== Create Single Thread ===
Worker thread running: DiplomaWorker
*/
