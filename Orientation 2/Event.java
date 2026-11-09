public class Event implements Comparable<Event> {
    private long time;
    private EventType type;

    public Event(EventType type, long time) {
        this.type = type;
        this.time = time;
    }

    public long getTime() {
        return time;
    }

    public EventType getType() {
        return type;
    }

    public int compareTo(Event e) {
        return Long.compare(this.time, e.time);
    }

    public String toString() {
        return type + " at " + time;
    }
}