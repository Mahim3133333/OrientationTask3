import eduni.distributions.Negexp;

public class OrientationTask3_6 {
    public static void main(String[] args) {

        Clock clock = Clock.getInstance();
        clock.setTime(0);

        EventList list = new EventList();

        Negexp generator = new Negexp(5);

        ArrivalProcess arrival =
                new ArrivalProcess(EventType.ARRIVAL, generator);

        for (int i = 0; i < 10; i++) {
            Event event = arrival.generate(list);
            clock.setTime(event.getTime());
        }

        System.out.println("Arrival events:");
        list.printEvents();

        System.out.println("Final clock time: " + clock.getTime());
    }
}