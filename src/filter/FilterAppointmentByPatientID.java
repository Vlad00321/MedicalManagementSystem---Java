package filter;

import domain.Appointment;

public class FilterAppointmentByPatientID implements AbstractFilter<Appointment> {
    private Integer patientID;

    public FilterAppointmentByPatientID(Integer patientID){this.patientID=patientID;}

    @Override
    public boolean accept(Appointment appointment) {
        return this.patientID.equals(appointment.getPatientId());
    }
}
