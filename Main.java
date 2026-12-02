package ProducerConsumerSystem;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        final int CAPACITY = 5;
        final int ITEMS = 10;

        SharedBuffer buffer = new SharedBuffer(CAPACITY);
        Dashboard dashboard = new Dashboard(buffer, ITEMS);

        Thread producer = new Thread(new Producer(buffer, dashboard, ITEMS), "Producer");
        Thread consumer = new Thread(new Consumer(buffer, dashboard, ITEMS), "Consumer");

        producer.start();
        consumer.start();

        producer.join();
        consumer.join();

        dashboard.finish();
    }
}

