package repository.appointment_repository;

import domain.Appointment;
import filter.AbstractFilter;
import repository.IRepository;
import repository.MemoryRepository;

import java.util.ArrayList;
import java.util.List;

public class FilteredAppointmentRepository extends MemoryRepository<Integer, Appointment> {
    private AbstractFilter<Appointment> appointmentFilter;
    private IRepository<Integer, Appointment> appointmentRepository;

    public FilteredAppointmentRepository(AbstractFilter<Appointment> appointmentFilter, IRepository<Integer,Appointment> appointmentRepository) {
        this.appointmentFilter = appointmentFilter;
        this.appointmentRepository = appointmentRepository;
    }

    @Override
    public Iterable<Appointment> getAll(){
        List<Appointment> filteredAppointmentsByCriteria = new ArrayList<>();
        for(Appointment appointment : appointmentRepository.getAll()){
            if(appointmentFilter.accept(appointment)){
                filteredAppointmentsByCriteria.add(appointment);
            }
        }
        return filteredAppointmentsByCriteria;
    }
}
