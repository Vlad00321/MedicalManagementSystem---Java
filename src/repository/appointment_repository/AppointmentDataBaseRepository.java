package repository.appointment_repository;

import domain.Appointment;
import repository.IRepository;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;

public class AppointmentDataBaseRepository implements IRepository<Integer, Appointment> {
    protected String URL;
    protected Connection connection = null;

    public AppointmentDataBaseRepository(String URL) {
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
    public void add(Integer idOfElementToAdd, Appointment validNewElement) {
        this.openConnection();
        try(PreparedStatement statement = connection.prepareStatement("INSERT INTO Appointment VALUES (?,?,?)")){
            statement.setInt(1,idOfElementToAdd);
            statement.setInt(2,validNewElement.getPatientId());
            statement.setObject(3,validNewElement.getDateOfAppointment());
            statement.executeUpdate();
        } catch (SQLException typeError) {
            throw new RuntimeException(typeError);
        }
        this.closeConnection();
    }

    @Override
    public void delete(Integer idToDelete) {
        this.openConnection();
        try(PreparedStatement statement = connection.prepareStatement("DELETE from Appointment WHERE id = ?")){
            statement.setInt(1,idToDelete);
            statement.executeUpdate();
        } catch (SQLException invalidIndex) {
            throw new RuntimeException(invalidIndex);
        }
        this.closeConnection();
    }

    @Override
    public Iterable<Appointment> getAll() {
        this.openConnection();
        try(PreparedStatement statement = connection.prepareStatement("SELECT * FROM Appointment")) {
            try(ResultSet queryResult = statement.executeQuery()){
                ArrayList<Appointment> databaseAppointmentList = new ArrayList<>();
                while(queryResult.next()){
                    databaseAppointmentList.add(new Appointment(queryResult.getObject("id",Integer.class),
                            queryResult.getObject("patientId", Integer.class),
                            queryResult.getObject("date",LocalDateTime.class)));
                }
                this.closeConnection();
                return databaseAppointmentList;
            } catch (SQLException invalidFormat) {
                throw new RuntimeException(invalidFormat);
            }
        } catch (SQLException invalidQuery) {
            throw new RuntimeException(invalidQuery);
        }
    }

    @Override
    public Appointment findById(Integer idToFind) {
        this.openConnection();
        try(PreparedStatement statement = connection.prepareStatement("SELECT * from Appointment WHERE id = ?")){
            statement.setInt(1,idToFind);
            try(ResultSet queryResult = statement.executeQuery()){
                if(queryResult.next()){
                    Appointment foundAppointment = new Appointment(idToFind,
                            queryResult.getObject("patientId",Integer.class),
                            queryResult.getObject("date", LocalDateTime.class));
                    this.closeConnection();
                    return foundAppointment;
                }
                else{
                    this.closeConnection();
                    return null;
                }
            } catch (SQLException invalidFormat) {
                throw new RuntimeException(invalidFormat);
            }
        } catch (SQLException invalidQuery) {
            throw new RuntimeException(invalidQuery);
        }
    }

    @Override
    public int getSize() {
        int appointmentCounter = 0;
        this.openConnection();
        try(PreparedStatement statement = connection.prepareStatement("SELECT * from Appointment")){
            ResultSet queryResult = statement.executeQuery();
            while(queryResult.next()) appointmentCounter++;
        } catch (SQLException invalidQuery) {
            throw new RuntimeException(invalidQuery);
        }
        this.closeConnection();
        return appointmentCounter;
    }

    @Override
    public void update(Integer idOfElementToUpdate, Appointment elementToUpdateWith) {
        this.openConnection();
        try(PreparedStatement statement = connection.prepareStatement("UPDATE Appointment SET patientId = ?, date = ? WHERE id = ?")){
            statement.setInt(1,elementToUpdateWith.getPatientId());
            statement.setObject(2,elementToUpdateWith.getDateOfAppointment());
            statement.setInt(3,idOfElementToUpdate);
            statement.executeUpdate();
        } catch (SQLException invalidQuery) {
            throw new RuntimeException(invalidQuery);
        }
        this.closeConnection();
    }
}
