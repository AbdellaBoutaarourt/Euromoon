public class Ticket {
    private static int ticketCounter = 1;

    private int ticketNumber;
    private Passenger passenger;
    private Journey journey;
    private TicketClass ticketClass;

    public enum TicketClass {
        FIRST_CLASS,
        SECOND_CLASS
    }

    public Ticket(Passenger passenger, Journey journey, TicketClass ticketClass) {
        this.ticketNumber = ticketCounter++;
        this.passenger = passenger;
        this.journey = journey;
        this.ticketClass = ticketClass;
    }

    public int getTicketNumber() {
        return ticketNumber;
    }

    public Passenger getPassenger() {
        return passenger;
    }

    public Journey getJourney() {
        return journey;
    }

    public TicketClass getTicketClass() {
        return ticketClass;
    }

    @Override
    public String toString() {
        return String.format("Ticket #%d - %s (%s) for journey %s -> %s at %s",
            ticketNumber, passenger.getFullName(), ticketClass,
            journey.getDepartureStation(), journey.getArrivalStation(),
            journey.getDepartureTime());
    }
}