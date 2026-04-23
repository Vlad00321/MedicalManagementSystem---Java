package repository.patient_repository;

import java.io.*;

public class PatientBinaryFileRepository extends PatientFileRepository{
    public PatientBinaryFileRepository(String patientRepositoryPath){
        super(patientRepositoryPath);
        readFromFile();
    }

    @Override
    protected void readFromFile() {
        try (ObjectInputStream patientInputStream = new ObjectInputStream(new FileInputStream(this.fileName))) {
            this.memoryElementsHashMap = (java.util.HashMap<Integer, domain.Patient>) patientInputStream.readObject();
        } catch (IOException | ClassNotFoundException inaccessibleFileOrInvalidObjectException) {
            throw new RuntimeException(inaccessibleFileOrInvalidObjectException);
        }
    }
    @Override
    protected void writeToFile(){
        try(ObjectOutputStream patientDisplayStream = new ObjectOutputStream(new FileOutputStream(this.fileName))) {
            patientDisplayStream.writeObject(this.memoryElementsHashMap);
        }
        catch (IOException inaccessibleFileException){
            throw new RuntimeException(inaccessibleFileException);
        }
    }
}
