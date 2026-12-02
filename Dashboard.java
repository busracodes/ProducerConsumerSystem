package ProducerConsumerSystem;

import java.util.ArrayDeque;
import java.util.Deque;

public class Dashboard {
    private static final int LOG_LINES = 6;
    private static final boolean ANSI = System.console() != null; // IDE consoles don't support ANSI

    private final SharedBuffer buffer;
    private final int total;
    private final Deque<String> events = new ArrayDeque<>();
    private int produced = 0;
    private int consumed = 0;
    private String producerStatus = "STARTING";
    private String consumerStatus = "STARTING";

    public Dashboard(SharedBuffer buffer, int total) {
        this.buffer = buffer;
        this.total = total;
    }

    public synchronized void producerStatus(String status) {
        producerStatus = status;
        render();
    }

    public synchronized void consumerStatus(String status) {
        consumerStatus = status;
        render();
    }

    public synchronized void onProduced(int item) {
        produced++;
        addEvent(Thread.currentThread().getName() + " produced item " + item);
        render();
    }

    public synchronized void onConsumed(int item) {
        consumed++;
        addEvent(Thread.currentThread().getName() + " consumed item " + item);
        render();
    }

    private void addEvent(String msg) {
        if (events.size() == LOG_LINES) events.removeFirst();
        events.addLast(msg);
    }

    private static String bar(int value, int max, char full, char empty) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < max; i++) sb.append(i < value ? full : empty);
        return sb.append("]").toString();
    }

    private void render() {
        int size;
        try {
            size = buffer.size();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return;
        }
        int cap = buffer.capacity();

        StringBuilder sb = new StringBuilder();
        if (ANSI) sb.append("\033[H\033[2J");
        else sb.append("\n");

        sb.append("==============================================\n");
        sb.append("        PRODUCER - CONSUMER DASHBOARD\n");
        sb.append("==============================================\n");
        sb.append(String.format(" BUFFER    %s %d/%d%s%n",
                bar(size, cap, '#', '-'), size, cap,
                size == cap ? "  FULL" : size == 0 ? "  EMPTY" : ""));
        sb.append("----------------------------------------------\n");
        sb.append(String.format(" PRODUCER  %-22s%n", producerStatus));
        sb.append(String.format("   progress %s %d/%d%n", bar(produced * 20 / total, 20, '=', ' '), produced, total));
        sb.append("----------------------------------------------\n");
        sb.append(String.format(" CONSUMER  %-22s%n", consumerStatus));
        sb.append(String.format("   progress %s %d/%d%n", bar(consumed * 20 / total, 20, '=', ' '), consumed, total));
        sb.append("----------------------------------------------\n");
        sb.append(" RECENT EVENTS\n");
        for (String e : events) sb.append("   ").append(e).append("\n");
        sb.append("==============================================\n");

        System.out.print(sb);
        System.out.flush();
    }

    public synchronized void finish() {
        producerStatus = "DONE";
        consumerStatus = "DONE";
        render();
        System.out.println("All done. Buffer closed cleanly.");
    }
}

