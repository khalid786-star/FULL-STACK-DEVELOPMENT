// Purpose: Read and configure thread name, ID, and daemon status.
public class ThreadPropertiesDemo {
    public static void main(String[] args) {
        Thread worker = new Thread(() -> {});
        worker.setName("ReportGenerator");
        worker.setDaemon(true);

        System.out.println("=== Thread Properties ===");
        System.out.println("Name: " + worker.getName() + " | Daemon: " + worker.isDaemon() + " | Alive: " + worker.isAlive());
    }
}
/* Expected Output:
=== Thread Properties ===
Name: ReportGenerator | Daemon: true | Alive: false
*/
