import java.util.LinkedList;

class ServicePoint {
    private LinkedList<Customer> queue = new LinkedList<>();
    private long totalServiceTime = 0;
    private int customersServed = 0;

    public void addToQueue(Customer a) {
        queue.addFirst(a);
    }

    public Customer removeFromQueue() {
        return queue.isEmpty() ? null : queue.removeLast();
    }

    public void serve() {
        while (!queue.isEmpty()) {
            Customer c = removeFromQueue();
            c.setEndTime(System.nanoTime());
            long waitTimeMs = c.getSpentTime() / 1_000_000;
            long serviceTime = (long) (Math.random() * 1000);

            try {
                Thread.sleep(serviceTime);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            totalServiceTime += serviceTime;
            customersServed++;

            long responseTime = waitTimeMs + serviceTime;
            System.out.println("Customer " + c.getId() + " | Wait: " + waitTimeMs +
                    "ms | Service: " + serviceTime + "ms | Response: " + responseTime + "ms");
        }
        if (customersServed > 0) {
            System.out.println("Average service time: " + (totalServiceTime / customersServed) + "ms");
        }
    }
}

class CustomerGenerator {
    public static void generateCustomers(int count, ServicePoint sp) {
        for (int i = 0; i < count; i++) {
            Customer c = new Customer();
            c.setStartTime(System.nanoTime());
            sp.addToQueue(c);
        }
    }
}

public class OrientationTask1_6 {
    public static void main(String[] args) {
        System.out.println("--- Test Run 1 ---");
        ServicePoint sp1 = new ServicePoint();
        CustomerGenerator.generateCustomers(5, sp1);
        sp1.serve();

        System.out.println("\n--- Test Run 2 ---");
        ServicePoint sp2 = new ServicePoint();
        CustomerGenerator.generateCustomers(3, sp2);
        sp2.serve();
    }
}