public class Customer {

    private static int nextId = 1;
    private int id;
    private double startTime;
    private double endTime;

    public Customer(double startTime) {
        id = nextId++;
        this.startTime = startTime;
    }

    public int getId() {
        return id;
    }

    public void setEndTime(double endTime) {
        this.endTime = endTime;
    }

    public double getTimeSpent() {
        return endTime - startTime;
    }
}