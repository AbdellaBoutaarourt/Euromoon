import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static EuromoonSystem system = new EuromoonSystem();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        initializeSampleData();

        boolean running = true;
        while (running) {
            printMenu();
            int choice = getIntInput("Enter your choice: ");

            try {
                switch (choice) {
                    case 1:
                        registerPassenger();
                        break;
                    case 2:
                        createJourney();
                        break;
                    case 3:
                        assignTrainToJourney();
                        break;
                    case 4:
                        sellTicket();
                        break;
                    case 5:
                        printBoardingList();
                        break;
                    case 6:
                        viewAllPassengers();
                        break;
                    case 7:
                        viewAllJourneys();
                        break;
                    case 0:
                        running = false;
                        System.out.println("Thank you for using Euromoon System!");
                        break;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }

            if (running) {
                System.out.println("\nPress Enter to continue...");
                scanner.nextLine();
            }
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("EUROMOON TRAIN SYSTEM");
        System.out.println("=".repeat(50));
        System.out.println("1. Register passenger");
        System.out.println("2. Create journey");
        System.out.println("3. Assign train to journey");
        System.out.println("4. Sell ticket to passenger");
        System.out.println("5. Print boarding list");
        System.out.println("6. View all passengers");
        System.out.println("7. View all journeys");
        System.out.println("0. Exit");
        System.out.println("=".repeat(50));
    }

    private static void registerPassenger() {
        System.out.println("\n--- Register Passenger ---");

        String firstName = getStringInput("First name: ");
        String lastName = getStringInput("Last name: ");
        String rrn = getStringInput("National registration number: ");
        LocalDate dob = getDateInput("Date of birth (yyyy-MM-dd): ");

        Passenger passenger = new Passenger(firstName, lastName, rrn, dob);
        system.registerPassenger(passenger);

        System.out.println("Passenger registered successfully!");
        System.out.println(passenger);
    }

    private static void createJourney() {
        System.out.println("\n--- Create Journey ---");

        String departure = getStringInput("Departure station: ");
        String arrival = getStringInput("Arrival station: ");
        LocalDateTime time = getDateTimeInput("Departure time (yyyy-MM-dd HH:mm): ");

        Journey journey = new Journey(departure, arrival, time);
        system.createJourney(journey);

        System.out.println("Journey created successfully!");
        System.out.println(journey);

        System.out.println("\nWould you like to assign staff now? (y/n)");
        if (scanner.nextLine().trim().equalsIgnoreCase("y")) {
            assignStaffToJourney(journey);
        }
    }

    private static void assignStaffToJourney(Journey journey) {
        System.out.println("\n--- Assign Staff ---");

        System.out.println("Creating driver (Conductor):");
        String driverFirst = getStringInput("Driver first name: ");
        String driverLast = getStringInput("Driver last name: ");
        String driverRrn = getStringInput("Driver RRN: ");
        LocalDate driverDob = getDateInput("Driver date of birth (yyyy-MM-dd): ");

        Conductor driver = new Conductor(driverFirst, driverLast, driverRrn, driverDob,
                                        Arrays.asList("Rijbewijs B1", "Veiligheid"));
        journey.setDriver(driver);

        System.out.println("\nCreating stewards (minimum 3 required):");
        for (int i = 1; i <= 3; i++) {
            System.out.println("\nSteward " + i + ":");
            String stewFirst = getStringInput("First name: ");
            String stewLast = getStringInput("Last name: ");
            String stewRrn = getStringInput("RRN: ");
            LocalDate stewDob = getDateInput("Date of birth (yyyy-MM-dd): ");

            Steward steward = new Steward(stewFirst, stewLast, stewRrn, stewDob,
                                         Arrays.asList("Veiligheid", "Toerisme"));
            journey.addSteward(steward);
        }

        System.out.println("\nStaff assigned successfully!");
    }

    private static void assignTrainToJourney() {
        System.out.println("\n--- Assign Train to Journey ---");

        List<Journey> journeys = system.getJourneys();
        if (journeys.isEmpty()) {
            System.out.println("No journeys available. Please create a journey first.");
            return;
        }

        System.out.println("Available journeys:");
        for (int i = 0; i < journeys.size(); i++) {
            System.out.println((i + 1) + ". " + journeys.get(i));
        }

        int journeyIndex = getIntInput("Select journey (1-" + journeys.size() + "): ") - 1;
        if (journeyIndex < 0 || journeyIndex >= journeys.size()) {
            System.out.println("Invalid journey selection.");
            return;
        }

        Journey journey = journeys.get(journeyIndex);

        System.out.println("\nSelect locomotive type:");
        System.out.println("1. Class 373 (Max 12 wagons)");
        System.out.println("2. Class 374 (Max 14 wagons)");

        int locoChoice = getIntInput("Choice: ");
        Locomotive locomotive;

        if (locoChoice == 1) {
            locomotive = new Class373();
        } else if (locoChoice == 2) {
            locomotive = new Class374();
        } else {
            System.out.println("Invalid choice.");
            return;
        }

        Train train = new Train(locomotive);

        int wagonCount = getIntInput("How many wagons to add (0-" + locomotive.getMaxWagons() + ")? ");

        for (int i = 0; i < wagonCount && i < locomotive.getMaxWagons(); i++) {
            int firstClass = getIntInput("Wagon " + (i + 1) + " - First class seats: ");
            int secondClass = getIntInput("Wagon " + (i + 1) + " - Second class seats: ");
            train.addWagon(new Wagon("W" + (i + 1), firstClass, secondClass));
        }

        system.assignTrainToJourney(journey, train);

        System.out.println("\nTrain assigned successfully!");
        System.out.println("Total capacity: " + train.getTotalCapacity() + " seats");
        System.out.println("First class: " + train.getTotalFirstClassCapacity());
        System.out.println("Second class: " + train.getTotalSecondClassCapacity());
    }

    private static void sellTicket() {
        System.out.println("\n--- Sell Ticket ---");

        List<Passenger> passengers = system.getPassengers();
        if (passengers.isEmpty()) {
            System.out.println("No passengers registered. Please register a passenger first.");
            return;
        }

        List<Journey> journeys = system.getJourneys();
        if (journeys.isEmpty()) {
            System.out.println("No journeys available. Please create a journey first.");
            return;
        }

        System.out.println("Registered passengers:");
        for (int i = 0; i < passengers.size(); i++) {
            System.out.println((i + 1) + ". " + passengers.get(i));
        }

        int passengerIndex = getIntInput("Select passenger (1-" + passengers.size() + "): ") - 1;
        if (passengerIndex < 0 || passengerIndex >= passengers.size()) {
            System.out.println("Invalid passenger selection.");
            return;
        }

        System.out.println("\nAvailable journeys:");
        for (int i = 0; i < journeys.size(); i++) {
            Journey j = journeys.get(i);
            System.out.println((i + 1) + ". " + j);
            if (j.getTrain() != null) {
                List<Ticket> sold = system.getTicketsForJourney(j);
                int firstSold = (int) sold.stream().filter(t -> t.getTicketClass() == Ticket.TicketClass.FIRST_CLASS).count();
                int secondSold = (int) sold.stream().filter(t -> t.getTicketClass() == Ticket.TicketClass.SECOND_CLASS).count();
                System.out.println("   Available: First class " + (j.getTrain().getTotalFirstClassCapacity() - firstSold) +
                                 ", Second class " + (j.getTrain().getTotalSecondClassCapacity() - secondSold));
            }
        }

        int journeyIndex = getIntInput("Select journey (1-" + journeys.size() + "): ") - 1;
        if (journeyIndex < 0 || journeyIndex >= journeys.size()) {
            System.out.println("Invalid journey selection.");
            return;
        }

        System.out.println("\nTicket class:");
        System.out.println("1. First class");
        System.out.println("2. Second class");

        int classChoice = getIntInput("Choice: ");
        Ticket.TicketClass ticketClass;

        if (classChoice == 1) {
            ticketClass = Ticket.TicketClass.FIRST_CLASS;
        } else if (classChoice == 2) {
            ticketClass = Ticket.TicketClass.SECOND_CLASS;
        } else {
            System.out.println("Invalid choice.");
            return;
        }

        Ticket ticket = system.sellTicket(passengers.get(passengerIndex), journeys.get(journeyIndex), ticketClass);

        System.out.println("\nTicket sold successfully!");
        System.out.println(ticket);
    }

    private static void printBoardingList() {
        System.out.println("\n--- Print Boarding List ---");

        List<Journey> journeys = system.getJourneys();
        if (journeys.isEmpty()) {
            System.out.println("No journeys available.");
            return;
        }

        System.out.println("Available journeys:");
        for (int i = 0; i < journeys.size(); i++) {
            System.out.println((i + 1) + ". " + journeys.get(i));
        }

        int journeyIndex = getIntInput("Select journey (1-" + journeys.size() + "): ") - 1;
        if (journeyIndex < 0 || journeyIndex >= journeys.size()) {
            System.out.println("Invalid journey selection.");
            return;
        }

        try {
            system.printBoardingList(journeys.get(journeyIndex));
        } catch (Exception e) {
            System.out.println("Error printing boarding list: " + e.getMessage());
        }
    }

    private static void viewAllPassengers() {
        System.out.println("\n--- All Registered Passengers ---");
        List<Passenger> passengers = system.getPassengers();

        if (passengers.isEmpty()) {
            System.out.println("No passengers registered.");
        } else {
            for (int i = 0; i < passengers.size(); i++) {
                System.out.println((i + 1) + ". " + passengers.get(i));
            }
        }
    }

    private static void viewAllJourneys() {
        System.out.println("\n--- All Journeys ---");
        List<Journey> journeys = system.getJourneys();

        if (journeys.isEmpty()) {
            System.out.println("No journeys created.");
        } else {
            for (int i = 0; i < journeys.size(); i++) {
                Journey j = journeys.get(i);
                System.out.println((i + 1) + ". " + j);
                List<Ticket> tickets = system.getTicketsForJourney(j);
                System.out.println("   Tickets sold: " + tickets.size());
            }
        }
    }

    private static void initializeSampleData() {
        try {
            Passenger p1 = new Passenger("Jan", "Vermeer", "85.01.01-001.01", LocalDate.of(1985, 1, 1));
            Passenger p2 = new Passenger("Marie", "Dubois", "90.05.15-002.02", LocalDate.of(1990, 5, 15));
            Passenger p3 = new Passenger("Hans", "Mueller", "88.11.20-003.03", LocalDate.of(1988, 11, 20));
            Passenger p4 = new Passenger("Sophie", "Dupont", "92.07.10-004.04", LocalDate.of(1992, 7, 10));

            system.registerPassenger(p1);
            system.registerPassenger(p2);
            system.registerPassenger(p3);
            system.registerPassenger(p4);

            System.out.println("Sample data initialized successfully!");
        } catch (Exception e) {
            System.out.println("Error initializing sample data: " + e.getMessage());
        }
    }

    private static String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int value = Integer.parseInt(scanner.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please try again.");
            }
        }
    }

    private static LocalDate getDateInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return LocalDate.parse(scanner.nextLine().trim());
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date format. Please use yyyy-MM-dd.");
            }
        }
    }

    private static LocalDateTime getDateTimeInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
                return LocalDateTime.parse(scanner.nextLine().trim(), formatter);
            } catch (DateTimeParseException e) {
                System.out.println("Invalid datetime format. Please use yyyy-MM-dd HH:mm.");
            }
        }
    }
}