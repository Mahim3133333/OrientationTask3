import eduni.distributions.ContinuousGenerator;

public class ArrivalProcess {

    private EventType type;
    private ContinuousGenerator generator;

    public ArrivalProcess(EventType type, ContinuousGenerator generator) {
        this.type = type;
        this.generator = generator;
    }

    public Event generate(EventList list) {
        double time = Clock.getInstance().getTime()
                + generator.sample();

        Event event = new Event(time, type);
        list.addEvent(event);

        return event;
    }
}
