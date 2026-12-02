package ProducerConsumerSystem;

import java.util.Random;

public class Producer implements Runnable {
    private final SharedBuffer buffer;
    private final Dashboard dashboard;
    private final int totalItems;
    private final Random random = new Random();

    public Producer(SharedBuffer buffer, Dashboard dashboard, int totalItems) {
        this.buffer = buffer;
        this.dashboard = dashboard;
        this.totalItems = totalItems;
    }

    @Override
    public void run() {
        for (int item = 1; item <= totalItems; item++) {
            try {
                dashboard.producerStatus("PRODUCING item " + item);
                Thread.sleep(200 + random.nextInt(600));
                dashboard.producerStatus("WAITING (buffer full?)");
                buffer.put(item);
                dashboard.onProduced(item);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                dashboard.producerStatus("INTERRUPTED");
                return;
            }
        }
        dashboard.producerStatus("DONE");
    }
}
