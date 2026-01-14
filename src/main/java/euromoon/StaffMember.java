import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public abstract class StaffMember extends Person {
    private List<String> certifications;

    public StaffMember(String firstName, String lastName, String nationalRegistrationNumber,
                      LocalDate dateOfBirth, List<String> certifications) {
        super(firstName, lastName, nationalRegistrationNumber, dateOfBirth);
        this.certifications = new ArrayList<>(certifications);
    }

    public List<String> getCertifications() {
        return new ArrayList<>(certifications);
    }

    public void addCertification(String certification) {
        if (!certifications.contains(certification)) {
            certifications.add(certification);
        }
    }

    public boolean hasCertification(String certification) {
        return certifications.contains(certification);
    }

    @Override
    public String toString() {
        return super.toString() + " - Certifications: " + certifications;
    }
}