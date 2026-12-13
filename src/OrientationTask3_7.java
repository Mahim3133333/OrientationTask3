import eduni.distributions.Negexp;

public class OrientationTask3_7 {
    public static void main(String[] args) {

        Clock clock = Clock.getInstance();
        clock.setTime(0);

        EventList list = new EventList();
        ServicePoint point = new ServicePoint();

        Negexp generator = new Negexp(5);

        ArrivalProcess arrival =
                new ArrivalProcess(EventType.ARRIVAL, generator);

        for (int i = 0; i < 10; i++) {
            Event event = arrival.generate(list);
            clock.setTime(event.getTime());
        }

        System.out.println("Last arrival time: " + clock.getTime());

        for (int i = 0; i < 10; i++) {
            Event event = list.removeEvent();

            Customer customer = new Customer(event.getTime());
            point.addToQueueue(customer);
        }

        clock.setTime(clock.getTime() + 5);

        System.out.println("Departure time: " + clock.getTime());

        while (!point.isEmpty()) {
            Customer customer = point.removeFromQueueue();
            customer.setEndTime(clock.getTime());

            System.out.println("Customer ID: " + customer.getId());
            System.out.println("Time spent: " + customer.getTimeSpent());
        }
    }
}