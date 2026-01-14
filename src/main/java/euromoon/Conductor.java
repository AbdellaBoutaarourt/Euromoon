import java.time.LocalDate;
import java.util.List;

public class Conductor extends StaffMember {

    public Conductor(String firstName, String lastName, String nationalRegistrationNumber,
                    LocalDate dateOfBirth, List<String> certifications) {
        super(firstName, lastName, nationalRegistrationNumber, dateOfBirth, certifications);
    }
}