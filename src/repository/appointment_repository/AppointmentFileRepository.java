package repository.appointment_repository;

import domain.Appointment;
import repository.MemoryRepository;

public abstract class AppointmentFileRepository extends MemoryRepository<Integer, Appointment> {
    protected String fileName;

    public AppointmentFileRepository(String fileName) {
        this.fileName = fileName;
        readFromFile();
    }

    @Override
    public void add(Integer idOfAppointmentToAdd, Appointment newAppointmentToAdd) {
        super.add(idOfAppointmentToAdd, newAppointmentToAdd);
        writeToFile();
    }

    @Override
    public void update(Integer idOfAppointmentToUpdate, Appointment updatedAppointment) {
        super.update(idOfAppointmentToUpdate, updatedAppointment);
        writeToFile();
    }

    @Override
    public void delete(Integer idOfAppointmentToDelete) {
        super.delete(idOfAppointmentToDelete);
        writeToFile();
    }

    @Override
    public int getSize() {
        return super.getSize();
    }

    @Override
    public Appointment findById(Integer idOfAppointmentToFind) {
        return super.findById(idOfAppointmentToFind);
    }

    @Override
    public Iterable<Appointment>getAll() {
        return super.getAll();
    }

    protected abstract void readFromFile();
    protected abstract void writeToFile();
}

