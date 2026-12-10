import java.util.LinkedList;

public class ServicePoint {
    private LinkedList<Customer> queue = new LinkedList<>();

    public void addToQueue(Customer c) {
        queue.addFirst(c);
    }

    public Customer removeFromQueue() {
        return queue.isEmpty() ? null : queue.removeLast();
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }
}