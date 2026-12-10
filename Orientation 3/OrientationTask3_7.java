import eduni.distributions.Negexp;

public class OrientationTask3_7 {
    public static void main(String[] args) {
        Clock clock = Clock.getInstance();
        clock.setTime(0);

        EventList eventList = new EventList();
        ArrivalProcess arrivalProcess = new ArrivalProcess(new Negexp(10), EventType.ARRIVAL);
        ServicePoint servicePoint = new ServicePoint();

        for (int i = 0; i < 10; i++) {
            arrivalProcess.generateNext(eventList);
        }

        System.out.println("Last event time: " + String.format("%.2f", clock.getTime()));

        while (!eventList.isEmpty()) {
            Event e = eventList.remove();
            Customer c = new Customer(e.getTime());
            servicePoint.addToQueue(c);
        }

        clock.setTime(clock.getTime() + 5);
        System.out.println("Clock after moving forward: " + String.format("%.2f", clock.getTime()));

        while (!servicePoint.isEmpty()) {
            Customer c = servicePoint.removeFromQueue();
            c.setDepartureTime(clock.getTime());
            System.out.printf("Customer %d | Arrival: %.2f | Departure: %.2f | Time in system: %.2f\n",
                    c.getId(), c.getArrivalTime(), clock.getTime(), c.getTimeInSystem());
        }
    }
}