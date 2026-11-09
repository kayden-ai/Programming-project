import java.util.PriorityQueue;

public class EventList {
    private PriorityQueue<Event> eventList;

    public EventList() {
        eventList = new PriorityQueue<>();
    }

    public void add(Event e) {
        eventList.add(e);
    }

    public Event remove() {
        return eventList.poll();
    }

    public void print() {
        PriorityQueue<Event> copy = new PriorityQueue<>(eventList);
        while (!copy.isEmpty()) {
            System.out.println(copy.poll());
        }
    }
}