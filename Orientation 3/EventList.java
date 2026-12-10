import java.util.PriorityQueue;

public class EventList {
    private PriorityQueue<Event> list;

    public EventList() {
        list = new PriorityQueue<>();
    }

    public void add(Event e) {
        list.add(e);
    }

    public Event remove() {
        return list.poll();
    }

    public boolean isEmpty() {
        return list.isEmpty();
    }

    public void print() {
        for (Event e : list) {
            System.out.println(e);
        }
    }
}