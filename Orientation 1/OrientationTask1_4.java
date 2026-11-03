import java.util.LinkedList;
import java.util.Scanner;

public class OrientationTask1_4 {
    public static void main(String[] args) {
        LinkedList<Customer> queue = new LinkedList<>();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("Action: 1 (Queue), 2 (Dequeue), 3 (Exit)");
            String choice = scanner.nextLine();

            if (choice.equals("1")) {
                Customer c = new Customer();
                c.setStartTime(System.nanoTime());
                queue.addFirst(c);
                System.out.println("Customer " + c.getId() + " queued.");
            } else if (choice.equals("2")) {
                if (!queue.isEmpty()) {
                    Customer c = queue.removeLast();
                    c.setEndTime(System.nanoTime());
                    System.out.println("Customer " + c.getId() + " dequeued. Time in queue (ns): " + c.getSpentTime());
                } else {
                    System.out.println("Queue is empty.");
                }
            } else if (choice.equals("3")) {
                running = false;
            }
        }
        scanner.close();
    }
}