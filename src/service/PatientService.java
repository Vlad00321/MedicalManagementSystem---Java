package service;
import action.ActionAdd;
import action.ActionManager;
import action.ActionRemove;
import action.ActionUpdate;
import domain.Patient;
import filter.AbstractFilter;
import repository.ExceptionRepository;
import repository.IRepository;
import repository.patient_repository.FilteredPatientRepository;

import javax.swing.*;

public class PatientService {
    private IRepository<Integer,Patient> patientRepository;
    private ActionManager<Integer,Patient> patientActionManager;

    public PatientService(IRepository<Integer,Patient> repository) {

        this.patientRepository = repository;
        this.patientActionManager = new ActionManager<>();
    }

    public Iterable<Patient> getAllPatients() {
        return patientRepository.getAll();
    }

    public void addPatient(int ID, String name, String email, String phoneNumber) throws ExceptionRepository {
        Patient newPatient = new Patient(ID, name, email, phoneNumber);
        for(Patient patient:patientRepository.getAll()){
            if(patient.equals(newPatient)) throw new ExceptionRepository("Patient already exists!");
        }
        patientActionManager.executeAction(new ActionAdd<Integer, Patient>(newPatient,this.patientRepository));
    }

    public void deletePatientById(int IDToDelete) throws ExceptionRepository {
        Patient deletedPatient = patientRepository.findById(IDToDelete);
        if(deletedPatient == null)
            throw new ExceptionRepository("Patient does not exist!");
        patientActionManager.executeAction(new ActionRemove<Integer, Patient>(deletedPatient,patientRepository));
    }

    public void updatePatientById(int IDToUpdate, String updatedPatientName, String updatedPatientEmail, String updatedPatientTelephoneNumber) throws ExceptionRepository {
        Patient outdatedPatient = patientRepository.findById(IDToUpdate);
        if(outdatedPatient == null)
            throw new ExceptionRepository("Patient does not exist!");
        patientActionManager.executeAction(new ActionUpdate<Integer, Patient>(outdatedPatient,new Patient(IDToUpdate,updatedPatientName,updatedPatientEmail,updatedPatientTelephoneNumber),patientRepository));
    }

    public Patient getPatientById(int IDOfSearchedPatient) {
        return this.patientRepository.findById(IDOfSearchedPatient);
    }

    public Iterable<Patient> getFilteredPatientsByCriteria(AbstractFilter<Patient> patientAbstractFilter) {
        FilteredPatientRepository filteredPatientRepository = new FilteredPatientRepository(patientAbstractFilter);
        return  filteredPatientRepository.getAll();
    }

    public boolean canUndo(){
        return patientActionManager.canUndo();
    }

    public boolean canRedo(){
        return patientActionManager.canRedo();
    }

    public void undo(){
        if(patientActionManager.canUndo())
            patientActionManager.undo();
    }

    public void redo(){
        if(patientActionManager.canRedo())
            patientActionManager.redo();
    }
}
//    private PatientRepository patientRepository;
//
//    public ArrayList<Patient> getAllPatients(){
//        return patientRepository.getAllPatients();
//    }
//    public void addPatient(Patient newPatient){
//        patientRepository.addPatient(newPatient);
//    }
//    public void removePatientById(int id){
//        patientRepository.removePatientById(id);
//    }
//    public void updatePatientById(int id, String name, String email, String telephoneNumber){
//        patientRepository.updatePatientById(id, name, email, telephoneNumber);
//    }
//}
