import eduni.distributions.Negexp;

public class OrientationTask3_6 {
    public static void main(String[] args) {
        Clock.getInstance().setTime(0);
        EventList eventList = new EventList();
        ArrivalProcess arrivalProcess = new ArrivalProcess(new Negexp(10), EventType.ARRIVAL);

        for (int i = 0; i < 10; i++) {
            arrivalProcess.generateNext(eventList);
        }

        eventList.print();
    }
}