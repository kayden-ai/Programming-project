public class Event implements Comparable<Event> {
    private EventType type;
    private double time;

    public Event(EventType type, double time) {
        this.type = type;
        this.time = time;
    }

    public EventType getType() {
        return type;
    }

    public double getTime() {
        return time;
    }

    public int compareTo(Event e) {
        return Double.compare(this.time, e.time);
    }

    public String toString() {
        return type + " at " + String.format("%.2f", time);
    }
}