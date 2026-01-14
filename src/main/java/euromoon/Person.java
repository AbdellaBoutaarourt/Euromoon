import java.time.LocalDate;

public abstract class Person {
    private String firstName;
    private String lastName;
    private String nationalRegistrationNumber;
    private LocalDate dateOfBirth;

    public Person(String firstName, String lastName, String nationalRegistrationNumber, LocalDate dateOfBirth) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.nationalRegistrationNumber = nationalRegistrationNumber;
        this.dateOfBirth = dateOfBirth;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getNationalRegistrationNumber() {
        return nationalRegistrationNumber;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }

    @Override
    public String toString() {
        return String.format("%s %s (RRN: %s, Born: %s)",
            firstName, lastName, nationalRegistrationNumber, dateOfBirth);
    }
}