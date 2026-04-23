package repository.patient_repository;

import domain.Patient;
import ui.Constants;

import java.io.*;

public class PatientTextFileRepository extends PatientFileRepository{
    public PatientTextFileRepository(String textFileName) {
        super(textFileName);
    }
    @Override
    protected void readFromFile(){
        try(BufferedReader textFileReader = new BufferedReader(new FileReader(this.fileName))){
            String debuffedLine = textFileReader.readLine();
            while(debuffedLine != null){
                String[] debuffedLineTokens = debuffedLine.split(",");
                int expectedNumberOfTokens = 4;
                if(debuffedLineTokens.length != expectedNumberOfTokens) continue;
                Integer debuffedPatientId = Integer.parseInt(debuffedLineTokens[Constants.PATIENT_ID].trim());
                String debuffedPatientName = debuffedLineTokens[Constants.PATIENT_NAME].trim();
                String debuffedPatientEmail = debuffedLineTokens[Constants.PATIENT_EMAIL].trim();
                String debuffedPatientPhoneNumber = debuffedLineTokens[Constants.PATIENT_PHONE_NUMBER].trim();
                Patient debuffedPatient = new Patient(debuffedPatientId, debuffedPatientName, debuffedPatientEmail, debuffedPatientPhoneNumber);
                memoryElementsHashMap.put(debuffedPatientId, debuffedPatient);
                debuffedLine = textFileReader.readLine();
            }
        }
        catch(IOException inaccessibleFileException){
            throw new RuntimeException(inaccessibleFileException);
        }
    }
    @Override
    protected void writeToFile(){
        try(BufferedWriter textFileWriter = new BufferedWriter(new FileWriter(this.fileName))){
            for(Patient patient : this.getAll()){
                textFileWriter.write(patient.toString() + "\n");
            }
        }
        catch(IOException inaccessibleFileException){
            throw new RuntimeException(inaccessibleFileException);
        }
    }
}
