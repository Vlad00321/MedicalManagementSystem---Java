package repository.patient_repository;

import domain.Patient;
import repository.IRepository;

import java.sql.*;
import java.util.ArrayList;

public class PatientDataBaseRepository implements IRepository<Integer, Patient> {
    protected String URL;
    protected Connection connection = null;

    public PatientDataBaseRepository(String URL) {
        this.URL = URL;
    }

    private void openConnection(){
        if(connection!=null){
            return;
        }
        try{
            this.connection = DriverManager.getConnection(this.URL);
        } catch (SQLException connectionError) {
            System.out.println("ERROR: " + connectionError.getMessage());
        }
    }

    private void closeConnection(){
        try{
            if (connection == null && connection.isClosed()){
                return;
            }
            this.connection.close();
            connection = null;
        } catch (SQLException connectionError) {
            System.out.println("ERROR: " + connectionError.getMessage());
        }
    }
    @Override
    public void add(Integer idOfElementToAdd, Patient validNewElement) {
        this.openConnection();
        try(PreparedStatement statement = connection.prepareStatement("INSERT INTO Patient VALUES(?,?,?,?)")){
            statement.setInt(1,validNewElement.getId());
            statement.setString(2,validNewElement.getName());
            statement.setString(3,validNewElement.getEmail());
            statement.setString(4,validNewElement.getTelephoneNumber());
            statement.executeUpdate();
            this.closeConnection();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void delete(Integer idToDelete) {
        this.openConnection();
        try(PreparedStatement statement = connection.prepareStatement("DELETE FROM Patient WHERE id = ?")){
            statement.setInt(1,idToDelete);
            statement.executeUpdate();
            this.closeConnection();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Iterable<Patient> getAll() {
        this.openConnection();
        try(PreparedStatement statement = connection.prepareStatement("SELECT * FROM Patient")){
            try(ResultSet queryResult = statement.executeQuery()){
                ArrayList<Patient> databasePatientsList = new ArrayList<>();
                while(queryResult.next()){
                    databasePatientsList.add(new Patient(queryResult.getObject("id",Integer.class),
                            queryResult.getString("name"),
                            queryResult.getString("email"),
                            queryResult.getString("telephoneNumber")));
                }
                this.closeConnection();
                return databasePatientsList;
            } catch (SQLException emptyDataBase) {
                throw new RuntimeException(emptyDataBase);
            }
        } catch (SQLException invalidQuery){
            throw new RuntimeException(invalidQuery);
        }
    }

    @Override
    public Patient findById(Integer idToFind) {
        this.openConnection();
        try(PreparedStatement statement = connection.prepareStatement("SELECT * FROM Patient where id = ?")){
            statement.setInt(1,idToFind);
            try(ResultSet queryResult = statement.executeQuery()){
                if(queryResult.next()){
                    Patient foundPatient = new Patient(idToFind,
                            queryResult.getString("name"),
                            queryResult.getString("email"),
                            queryResult.getString("telephoneNumber"));
                    this.closeConnection();
                    return foundPatient;
                }
                else{
                    this.closeConnection();
                    return null;
                }
            }
        } catch (SQLException invalidQuery) {
            throw new RuntimeException(invalidQuery);
        }
    }

    @Override
    public int getSize() {
        int patientCounter = 0;
        this.openConnection();
        try(PreparedStatement statement = connection.prepareStatement("SELECT * FROM Patient")){
            ResultSet queryResult = statement.executeQuery();
            while(queryResult.next()) patientCounter++;
            this.closeConnection();
            return patientCounter;
        } catch (SQLException invalidQuery) {
            throw new RuntimeException(invalidQuery);
        }
    }

    @Override
    public void update(Integer idOfElementToUpdate, Patient elementToUpdateWith) {
        this.openConnection();
        try(PreparedStatement statement = connection.prepareStatement("UPDATE Patient SET name = ?, email = ?, telephoneNumber = ? WHERE id = ?")){
            statement.setInt(4,idOfElementToUpdate);
            statement.setString(1,elementToUpdateWith.getName());
            statement.setString(2,elementToUpdateWith.getEmail());
            statement.setString(3,elementToUpdateWith.getTelephoneNumber());
            statement.executeUpdate();
            this.closeConnection();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
