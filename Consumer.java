// Consumer.java
package ProducerConsumerSystem;

import java.util.Random;

public class Consumer implements Runnable {
    private final SharedBuffer buffer;
    private final Dashboard dashboard;
    private final int totalItems;
    private final Random random = new Random();

    public Consumer(SharedBuffer buffer, Dashboard dashboard, int totalItems) {
        this.buffer = buffer;
        this.dashboard = dashboard;
        this.totalItems = totalItems;
    }

    @Override
    public void run() {
        for (int i = 1; i <= totalItems; i++) {
            try {
                dashboard.consumerStatus("WAITING (buffer empty?)");
                int item = buffer.take();
                dashboard.onConsumed(item);
                dashboard.consumerStatus("PROCESSING item " + item);
                Thread.sleep(300 + random.nextInt(800));
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                dashboard.consumerStatus("INTERRUPTED");
                return;
            }
        }
        dashboard.consumerStatus("DONE");
    }
}
