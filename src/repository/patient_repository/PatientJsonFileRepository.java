package repository.patient_repository;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import domain.Patient;

import java.io.*;

public class PatientJsonFileRepository extends PatientFileRepository {

    public PatientJsonFileRepository(String fileName) {
        super(fileName);
    }

    @Override
    protected void readFromFile() {
        Gson gsonParser = new Gson();
        try(Reader jsonFileReader = new FileReader(this.fileName)){
            Patient[] parsedPatients = gsonParser.fromJson(jsonFileReader, Patient[].class);
            for(Patient patient:parsedPatients)
                memoryElementsHashMap.put(patient.getId(),patient);
        }catch(IOException ioException){
            throw new RuntimeException(ioException);
        }
    }

    @Override
    protected void writeToFile() {
        Gson gsonConverter = new GsonBuilder().setPrettyPrinting().create();
        try(Writer jsonFileWriter = new FileWriter(this.fileName)){
            gsonConverter.toJson(memoryElementsHashMap.values(),jsonFileWriter);
        } catch(IOException ioException){
            throw new RuntimeException(ioException);
        }
    }
}
