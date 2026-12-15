// Purpose: Coordinate producer and consumer threads using wait() and notify().
public class InterThreadCommDemo {
    static class MessageBox {
        String message;
        boolean ready = false;

        synchronized void produce(String msg) {
            message = msg;
            ready = true;
            notify();
        }

        synchronized String consume() throws InterruptedException {
            while (!ready) {
                wait();
            }
            return message;
        }
    }

    public static void main(String[] args) throws InterruptedException {
        MessageBox box = new MessageBox();
        Thread consumer = new Thread(() -> {
            try {
                System.out.println("Consumed: " + box.consume());
            } catch (InterruptedException ignored) {
            }
        });
        Thread producer = new Thread(() -> box.produce("Lab Marks Ready"));

        System.out.println("=== Inter-Thread Communication ===");
        consumer.start();
        Thread.sleep(20);
        producer.start();
        consumer.join();
        producer.join();
    }
}
/* Expected Output:
=== Inter-Thread Communication ===
Consumed: Lab Marks Ready
*/
