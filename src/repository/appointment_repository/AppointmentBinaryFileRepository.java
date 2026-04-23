package repository.appointment_repository;

import domain.Appointment;

import java.io.*;

public class AppointmentBinaryFileRepository extends AppointmentFileRepository{
    public AppointmentBinaryFileRepository(String appointmentFileName) {
        super(appointmentFileName);
    }
    @Override
    protected void readFromFile() {
        try(ObjectInputStream appointmentInputStream = new ObjectInputStream(new FileInputStream(fileName))){
            this.memoryElementsHashMap = (java.util.HashMap<Integer, Appointment>)appointmentInputStream.readObject();
        }
        catch(IOException|ClassNotFoundException inaccessibleFileOrInvalidObjectException){
            throw new RuntimeException(inaccessibleFileOrInvalidObjectException);
        }
    }
    @Override
    protected void writeToFile() {
        try(ObjectOutputStream appointmentDisplayStream = new ObjectOutputStream(new FileOutputStream(fileName))){
            appointmentDisplayStream.writeObject(memoryElementsHashMap);
        }
        catch(IOException inaccessibleFileException){
            throw new RuntimeException(inaccessibleFileException);
        }
    }
}
