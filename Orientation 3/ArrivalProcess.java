import eduni.distributions.ContinuousGenerator;

public class ArrivalProcess {
    private ContinuousGenerator generator;
    private EventType type;

    public ArrivalProcess(ContinuousGenerator generator, EventType type) {
        this.generator = generator;
        this.type = type;
    }

    public void generateNext(EventList eventList) {
        double nextTime = Clock.getInstance().getTime() + generator.sample();
        Clock.getInstance().setTime(nextTime);
        eventList.add(new Event(type, nextTime));
    }
}