package repository.appointment_repository;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import domain.Appointment;
import java.io.*;
import java.time.LocalDateTime;

public class AppointmentJsonFileRepository extends AppointmentFileRepository{
    public AppointmentJsonFileRepository(String fileName) {
        super(fileName);
    }

    @Override
    protected void readFromFile() {
        Gson gsonParser = new GsonBuilder().registerTypeAdapter(LocalDateTime.class, new LocalDateTimeTypeAdapter())  // ← THIS LINE!
                .create();
        try(Reader jsonFileReader = new FileReader(this.fileName)){
            Appointment[] parsedAppointments = gsonParser.fromJson(jsonFileReader, Appointment[].class);
            for(Appointment appointment:parsedAppointments)
                memoryElementsHashMap.put(appointment.getId(),appointment);
        }catch(IOException ioException){
            throw new RuntimeException(ioException);
        }
    }

    @Override
    protected void writeToFile() {
        Gson gsonConverter = new GsonBuilder()
                .registerTypeAdapter(LocalDateTime.class, new LocalDateTimeTypeAdapter())
                .setPrettyPrinting()
                .create();
        try(Writer jsonFileWriter = new FileWriter(this.fileName)){
            gsonConverter.toJson(memoryElementsHashMap.values(),jsonFileWriter);
        } catch(IOException ioException){
            throw new RuntimeException(ioException);
        }
    }
}
