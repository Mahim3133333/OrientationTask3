public class OrientationTask3_5 {
    public static void main(String[] args) {

        Clock clock1 = Clock.getInstance();

        System.out.println("Start time: " + clock1.getTime());

        clock1.setTime(10);
        System.out.println("Current time: " + clock1.getTime());

        Clock clock2 = Clock.getInstance();

        clock2.setTime(20);

        System.out.println("Clock 1 time: " + clock1.getTime());
        System.out.println("Clock 2 time: " + clock2.getTime());

        System.out.println("Same clock: " + (clock1 == clock2));
    }
}