import java.time.LocalDate;

public class Passenger extends Person {

    public Passenger(String firstName, String lastName, String nationalRegistrationNumber, LocalDate dateOfBirth) {
        super(firstName, lastName, nationalRegistrationNumber, dateOfBirth);
    }
}