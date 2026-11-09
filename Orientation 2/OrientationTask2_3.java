public class OrientationTask2_3 {
    public static void main(String[] args) {
        EventList list = new EventList();

        list.add(new Event(EventType.EXIT, 25));
        list.add(new Event(EventType.ARRIVAL, 10));
        list.add(new Event(EventType.ARRIVAL, 5));
        list.add(new Event(EventType.EXIT, 15));

        Event nextEvent = list.remove();
        System.out.println("Removed: " + nextEvent);

        System.out.println("Remaining events in order:");
        list.print();
    }
}