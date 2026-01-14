public class Wagon {
    private String wagonNumber;
    private int firstClassSeats;
    private int secondClassSeats;

    public Wagon(String wagonNumber, int firstClassSeats, int secondClassSeats) {
        this.wagonNumber = wagonNumber;
        this.firstClassSeats = firstClassSeats;
        this.secondClassSeats = secondClassSeats;
    }

    public String getWagonNumber() {
        return wagonNumber;
    }

    public int getFirstClassSeats() {
        return firstClassSeats;
    }

    public int getSecondClassSeats() {
        return secondClassSeats;
    }

    public int getTotalSeats() {
        return firstClassSeats + secondClassSeats;
    }

    @Override
    public String toString() {
        return String.format("Wagon %s (1st: %d, 2nd: %d)", wagonNumber, firstClassSeats, secondClassSeats);
    }
}