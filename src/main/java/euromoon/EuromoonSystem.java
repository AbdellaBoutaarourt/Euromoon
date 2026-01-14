import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EuromoonSystem {
    private List<Passenger> passengers;
    private List<Journey> journeys;
    private Map<Journey, List<Ticket>> ticketsByJourney;

    public EuromoonSystem() {
        this.passengers = new ArrayList<>();
        this.journeys = new ArrayList<>();
        this.ticketsByJourney = new HashMap<>();
    }

    public void registerPassenger(Passenger passenger) throws IllegalArgumentException {
        for (Passenger p : passengers) {
            if (p.getNationalRegistrationNumber().equals(passenger.getNationalRegistrationNumber())) {
                throw new IllegalArgumentException("Passenger with this national registration number already exists");
            }
        }
        passengers.add(passenger);
    }

    public void createJourney(Journey journey) {
        journeys.add(journey);
        ticketsByJourney.put(journey, new ArrayList<>());
    }

    public void assignTrainToJourney(Journey journey, Train train) throws IllegalArgumentException {
        if (!journeys.contains(journey)) {
            throw new IllegalArgumentException("Journey not found in system");
        }
        journey.setTrain(train);
    }

    public Ticket sellTicket(Passenger passenger, Journey journey, Ticket.TicketClass ticketClass)
            throws IllegalArgumentException {

        if (!passengers.contains(passenger)) {
            throw new IllegalArgumentException("Passenger not registered in system");
        }

        if (!journeys.contains(journey)) {
            throw new IllegalArgumentException("Journey not found in system");
        }

        if (journey.getTrain() == null) {
            throw new IllegalArgumentException("No train assigned to this journey");
        }

        // Ensure required staff are assigned: at least a driver and 3 stewards
        if (journey.getDriver() == null) {
            throw new IllegalArgumentException("Journey does not have a driver assigned");
        }

        if (journey.getStewards() == null || journey.getStewards().size() < 3) {
            throw new IllegalArgumentException("Journey requires at least 3 stewards assigned");
        }

        List<Ticket> soldTickets = ticketsByJourney.get(journey);

        int firstClassSold = 0;
        int secondClassSold = 0;

        for (Ticket ticket : soldTickets) {
            if (ticket.getTicketClass() == Ticket.TicketClass.FIRST_CLASS) {
                firstClassSold++;
            } else {
                secondClassSold++;
            }
        }

        if (ticketClass == Ticket.TicketClass.FIRST_CLASS) {
            if (firstClassSold >= journey.getTrain().getTotalFirstClassCapacity()) {
                throw new IllegalArgumentException("No first class seats available");
            }
        } else {
            if (secondClassSold >= journey.getTrain().getTotalSecondClassCapacity()) {
                throw new IllegalArgumentException("No second class seats available");
            }
        }

        Ticket ticket = new Ticket(passenger, journey, ticketClass);
        soldTickets.add(ticket);
        return ticket;
    }

    public void printBoardingList(Journey journey) throws IllegalArgumentException, IOException {
        if (!journeys.contains(journey)) {
            throw new IllegalArgumentException("Journey not found in system");
        }

        List<Ticket> tickets = ticketsByJourney.get(journey);

        String fileName = journey.getDepartureStation() + "_" + journey.getArrivalStation() + "_" +
                         journey.getDepartureTime().toString().replace(":", "-") + ".txt";

        try (FileWriter writer = new FileWriter(fileName)) {
            writer.write("=".repeat(60) + "\n");
            writer.write("BOARDING LIST\n");
            writer.write("=".repeat(60) + "\n");
            writer.write("Journey: " + journey.getDepartureStation() + " -> " + journey.getArrivalStation() + "\n");
            writer.write("Departure: " + journey.getDepartureTime() + "\n");
            writer.write("Train: " + (journey.getTrain() != null ? journey.getTrain().getLocomotive().getModel() : "Not assigned") + "\n");
            writer.write("=".repeat(60) + "\n\n");

            writer.write(String.format("%-5s %-20s %-20s %-15s %-12s\n",
                "No.", "First Name", "Last Name", "RRN", "Class"));
            writer.write("-".repeat(75) + "\n");

            int counter = 1;
            for (Ticket ticket : tickets) {
                Passenger p = ticket.getPassenger();
                writer.write(String.format("%-5d %-20s %-20s %-15s %-12s\n",
                    counter++,
                    p.getFirstName(),
                    p.getLastName(),
                    p.getNationalRegistrationNumber(),
                    ticket.getTicketClass() == Ticket.TicketClass.FIRST_CLASS ? "First" : "Second"));
            }

            writer.write("\n" + "=".repeat(60) + "\n");
            writer.write("Total passengers: " + tickets.size() + "\n");
            writer.write("=".repeat(60) + "\n");
        }

        System.out.println("Boarding list saved to: " + fileName);
    }

    public List<Passenger> getPassengers() {
        return new ArrayList<>(passengers);
    }

    public List<Journey> getJourneys() {
        return new ArrayList<>(journeys);
    }

    public List<Ticket> getTicketsForJourney(Journey journey) {
        return new ArrayList<>(ticketsByJourney.getOrDefault(journey, new ArrayList<>()));
    }
}