package service;

import action.ActionAdd;
import action.ActionManager;
import action.ActionRemove;
import action.ActionUpdate;
import domain.Appointment;
import domain.Patient;
import filter.AbstractFilter;
import repository.ExceptionRepository;
import repository.IRepository;
import repository.appointment_repository.FilteredAppointmentRepository;

import java.time.LocalDateTime;

public class AppointmentService {
    private IRepository<Integer, Appointment> appointmentRepository;
    private IRepository<Integer,Patient> patientRepository;
    private ActionManager<Integer,Appointment> appointmentActionManager;
    public AppointmentService(IRepository<Integer,Appointment> appointmentRepository,  IRepository<Integer,Patient> patientRepository) {
        this.appointmentRepository = appointmentRepository;
        this.patientRepository = patientRepository;
        this.appointmentActionManager = new ActionManager<>();
    }

    public Iterable<Appointment> getAllAppointments(){return appointmentRepository.getAll();}

    public void addAppointment(int newID, int newPatientID, LocalDateTime newDateOfAppointment) throws ExceptionRepository {
        Appointment newAppointment = new Appointment(newID,newPatientID,newDateOfAppointment);
        if(patientRepository.findById(newPatientID) == null) throw new ExceptionRepository("Cannot make an appointment to a nonexisting patient!");
        for(Appointment appointment : this.appointmentRepository.getAll()){
            if(appointment.equals(newAppointment)) throw new ExceptionRepository("Appointment already exists!");
        }
        appointmentActionManager.executeAction(new ActionAdd<Integer, Appointment>(newAppointment,appointmentRepository));
    }

    public void deleteAppointmentByID(int IDToDelete) throws ExceptionRepository {
        Appointment deletedAppointment = appointmentRepository.findById(IDToDelete);
        if(deletedAppointment == null)
            throw new ExceptionRepository("Appointment does not exist!");
        appointmentActionManager.executeAction(new ActionRemove<Integer, Appointment>(deletedAppointment,appointmentRepository));
    }

    public void updateAppointmentByID(int IDToUpdate, int updatedPatientID, LocalDateTime updatedDateOfAppointment) throws ExceptionRepository{
        if(patientRepository.findById(updatedPatientID)== null) throw new ExceptionRepository("Cannot update an appointment to a nonexisting patient!");
        if(appointmentRepository.findById(IDToUpdate) == null) throw new ExceptionRepository("Appointment does not exist!");
        appointmentActionManager.executeAction(new ActionUpdate<Integer, Appointment>(appointmentRepository.findById(IDToUpdate),
                new Appointment(IDToUpdate,updatedPatientID,updatedDateOfAppointment),appointmentRepository));
    }

    public Appointment getAppointmentByID(int IDOfSearchedAppointment) throws ExceptionRepository {
        Appointment searchedAppointmentResult = appointmentRepository.findById(IDOfSearchedAppointment);
        if(searchedAppointmentResult == null) throw new ExceptionRepository("Appointment does not exist!");
        return  searchedAppointmentResult;
    }

    public Iterable<Appointment> getFilteredAppointmentByCriteria(AbstractFilter<Appointment> appointmentAbstractFilter) {
        FilteredAppointmentRepository filteredAppointmentRepository = new FilteredAppointmentRepository(appointmentAbstractFilter, appointmentRepository);
        return filteredAppointmentRepository.getAll();
    }
    public boolean canUndo(){
        return appointmentActionManager.canUndo();
    }

    public boolean canRedo(){
        return appointmentActionManager.canRedo();
    }

    public void undo(){
        if(appointmentActionManager.canUndo())
            appointmentActionManager.undo();
    }

    public void redo(){
        if(appointmentActionManager.canRedo())
            appointmentActionManager.redo();
    }
}
