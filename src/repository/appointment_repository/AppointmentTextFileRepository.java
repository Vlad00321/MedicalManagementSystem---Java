package repository.appointment_repository;

import domain.Appointment;
import ui.Constants;

import java.io.*;
import java.time.LocalDateTime;

public class AppointmentTextFileRepository extends AppointmentFileRepository {
    public AppointmentTextFileRepository(String appointmentFileName) {
        super(appointmentFileName);
    }
    @Override
    protected void readFromFile() {
        try(BufferedReader textFileReader = new BufferedReader(new FileReader(fileName))){
            String debuffedLine = textFileReader.readLine();
            while(debuffedLine != null){
                String[] debuffedLineTokens = debuffedLine.split(",");
                int expectedNumberOfTokens = 3;
                if(debuffedLineTokens.length != expectedNumberOfTokens) continue;
                Integer debuffedAppointmentID = Integer.parseInt(debuffedLineTokens[Constants.APPOINTMENT_ID].trim());
                Integer debuffedPatientID = Integer.parseInt(debuffedLineTokens[Constants.APPOINTMENT_PATIENT_ID].trim());
                LocalDateTime debuffedDateTime = LocalDateTime.parse(debuffedLineTokens[Constants.APPOINTMENT_DATE_TIME].trim());
                Appointment debuffedAppointment = new Appointment(debuffedAppointmentID, debuffedPatientID, debuffedDateTime);
                memoryElementsHashMap.put(debuffedAppointmentID, debuffedAppointment);
                debuffedLine = textFileReader.readLine();
            }
        }
        catch(IOException inaccessibleFileException){
            throw new RuntimeException(inaccessibleFileException);
        }
    }
    @Override
    protected void writeToFile() {
        try (BufferedWriter textFileWriter = new BufferedWriter(new FileWriter(fileName))) {
            for (Appointment appointment : memoryElementsHashMap.values()) {
                textFileWriter.write(appointment.toString() + "\n");
            }
        } catch (IOException inaccessibleFileException) {
            throw new RuntimeException(inaccessibleFileException);
        }
    }
}
