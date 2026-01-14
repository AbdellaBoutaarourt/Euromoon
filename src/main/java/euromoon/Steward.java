import java.time.LocalDate;
import java.util.List;

public class Steward extends StaffMember {

    public Steward(String firstName, String lastName, String nationalRegistrationNumber,
                   LocalDate dateOfBirth, List<String> certifications) {
        super(firstName, lastName, nationalRegistrationNumber, dateOfBirth, certifications);
    }
}