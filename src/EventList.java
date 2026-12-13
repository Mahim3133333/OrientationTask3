import java.util.PriorityQueue;

public class EventList {

    private PriorityQueue<Event> events = new PriorityQueue<>();

    public void addEvent(Event event) {
        events.add(event);
    }

    public Event removeEvent() {
        return events.poll();
    }

    public Event getNextEvent() {
        return events.peek();
    }

    public void printEvents() {
        PriorityQueue<Event> copy = new PriorityQueue<>(events);

        while (!copy.isEmpty()) {
            System.out.println(copy.poll());
        }
    }
}