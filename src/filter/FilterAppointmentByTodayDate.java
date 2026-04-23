package filter;

import domain.Appointment;

import java.time.LocalDate;

public class FilterAppointmentByTodayDate implements AbstractFilter<Appointment> {

    public FilterAppointmentByTodayDate() {}

    @Override
    public boolean accept(Appointment appointment) {
        return appointment.getDateOfAppointment().toLocalDate().equals(LocalDate.now());
    }
}
