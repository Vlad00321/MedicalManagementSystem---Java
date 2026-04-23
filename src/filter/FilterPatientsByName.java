package filter;

import domain.Patient;

public class FilterPatientsByName implements AbstractFilter<Patient> {
    String patientName;
    public FilterPatientsByName(String patientName) {
        this.patientName = patientName;
    }
    @Override
    public boolean accept(Patient patientToCheckNameEquality) {
        return this.patientName.equals(patientToCheckNameEquality.getName());
    }
}
