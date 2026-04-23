package repository.patient_repository;

import domain.Patient;
import repository.MemoryRepository;

public abstract class PatientFileRepository extends MemoryRepository<Integer,Patient> {
    protected String fileName;
    public PatientFileRepository(String fileName) {
        this.fileName = fileName;
        readFromFile();
    }

    @Override
    public void add(Integer IDofPatientToAdd,Patient patientToAddToFile){
        super.add(IDofPatientToAdd,patientToAddToFile);
        writeToFile();
    }

    @Override
    public void update(Integer IDofPatientToUpdate,Patient patientToUpdateIntoFile){
        super.update(IDofPatientToUpdate,patientToUpdateIntoFile);
        writeToFile();
    }

    @Override
    public void delete(Integer IDofPatientToDelete){
        super.delete(IDofPatientToDelete);
        writeToFile();
    }

    @Override
    public int getSize(){
        return super.getSize();
    }

    @Override
    public Patient findById(Integer IDofPatientToFind){
        return super.findById(IDofPatientToFind);
    }

    @Override
    public Iterable<Patient> getAll(){
        return super.getAll();
    }

    protected abstract void readFromFile();
    protected abstract void writeToFile();
}
