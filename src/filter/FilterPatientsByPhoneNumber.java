package filter;
import domain.Patient;

public class FilterPatientsByPhoneNumber implements AbstractFilter<Patient> {
    String patientPhoneNumber;
    public FilterPatientsByPhoneNumber(String patientPhoneNumber) {
        this.patientPhoneNumber = patientPhoneNumber;
    }
    @Override
    public boolean accept(Patient patientToCheckPhoneNumberEquality) {
        return this.patientPhoneNumber.equals(patientToCheckPhoneNumberEquality.getTelephoneNumber());
    }
}
