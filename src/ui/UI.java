package ui;

import domain.Appointment;
import filter.FilterAppointmentByPatientID;
import filter.FilterAppointmentByTodayDate;
import repository.ExceptionRepository;
import service.AppointmentService;
import service.PatientService;
import domain.Patient;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class UI {
    private PatientService patientService;
    private AppointmentService appointmentService;
    public UI(PatientService patientService, AppointmentService appointmentService) {
        this.patientService = patientService;
        this.appointmentService = appointmentService;
    }

    public void addPatient(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the credentials for the patient you want to add:");
        System.out.println("Enter Patient ID:");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.println("Enter Patient Name:");
        String name = scanner.nextLine();
        System.out.println("Enter Patient Address:");
        String address = scanner.nextLine();
        System.out.println("Enter Patient Phone Number:");
        String phoneNumber = scanner.nextLine();
        try {
            patientService.addPatient(id, name, address, phoneNumber);
            System.out.println("Patient added successfully.");
        }
        catch (ExceptionRepository addPatientFunctionalityException){
            System.out.println(addPatientFunctionalityException.getExceptionMessage());
        }
    }

    public void addAppointment(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the appointment details for your appointment:");
        System.out.println("Enter Appointment ID:");
        int appointmentID = scanner.nextInt();
        System.out.println("Enter Patient ID:");
        int patientID = scanner.nextInt();
        scanner.nextLine();
        System.out.println("Enter Appointment Date (dd/MM/yyyy HH:mm):");
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        LocalDateTime date = LocalDateTime.parse(scanner.nextLine(), formatter);
        try{
            appointmentService.addAppointment(appointmentID, patientID, date);
            System.out.println("Appointment added successfully.");
        }
        catch (ExceptionRepository addAppointmentFunctionalityException){
            System.out.println(addAppointmentFunctionalityException.getExceptionMessage());
        }
    }

    public void deletePatientById(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the ID of the Patient you want to delete:");
        int idToDelete = scanner.nextInt();
        try{
            patientService.deletePatientById(idToDelete);
            System.out.println("Patient deleted successfully.");
        }
        catch(ExceptionRepository deletePatientFunctionalityException){
            System.out.println(deletePatientFunctionalityException.getExceptionMessage());
        }

    }

    public void deleteAppointmentById(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the ID of the Appointment you want to delete:");
        int IDToDelete = scanner.nextInt();
        try{
            appointmentService.deleteAppointmentByID(IDToDelete);
            System.out.println("Appointment deleted successfully.");
        }
        catch(ExceptionRepository deleteAppointmentFunctionalityException){
            System.out.println(deleteAppointmentFunctionalityException.getExceptionMessage());
        }
    }

    public void updatePatientById() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the ID of the patient you want to update:");
        int selectedId = scanner.nextInt();
        scanner.nextLine();
        System.out.println("Enter new patient Name:");
        String newName = scanner.nextLine();
        System.out.println("Enter new patient Address:");
        String newEmail = scanner.nextLine();
        System.out.println("Enter new patient Phone Number:");
        String newPhoneNumber = scanner.nextLine();
        Patient updatedPatient = new Patient(selectedId, newName, newEmail, newPhoneNumber);
        try{
            patientService.updatePatientById(selectedId, newName, newEmail, newPhoneNumber);
            System.out.println("Patient updated successfully.");
        }
        catch(ExceptionRepository updatePatientFunctionalityException){
            System.out.println(updatePatientFunctionalityException.getExceptionMessage());
        }
    }

    public void updateAppointmentById() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the ID of the appointment you want to update:");
        int selectedID = scanner.nextInt();
        scanner.nextLine();
        System.out.println("Enter new patient ID");
        int updatedPatientID = scanner.nextInt();
        scanner.nextLine();
        System.out.println("Enter new appointment Date(dd/MM/yyyy HH:mm):");
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        LocalDateTime updatedDateOfAppointment = LocalDateTime.parse(scanner.nextLine(), formatter);
        try{
            appointmentService.updateAppointmentByID(selectedID, updatedPatientID,updatedDateOfAppointment);
            System.out.println("Appointment updated successfully.");
        }
        catch(ExceptionRepository updateAppointmentFunctionalityException){
            System.out.println(updateAppointmentFunctionalityException.getExceptionMessage());
        }
    }

    public void displayAllPatients(){
        System.out.println("The list of patients is:");
        for(Patient patient : patientService.getAllPatients()){
            System.out.println(patient);
        }
    }

    public void displayAllAppointments(){
        System.out.println("The list of appointments is:");
        for(Appointment appointment : appointmentService.getAllAppointments()){
            System.out.println(appointment);
        }
    }

    public void displayPatientById(){
        System.out.println("Enter the patient ID:");
        Scanner scanner = new Scanner(System.in);
        int id = scanner.nextInt();
        Patient searchedPatient = patientService.getPatientById(id);
        if (searchedPatient == null)
            System.out.println("Patient not found!");
        else
            System.out.println("The patient with the id " + id + " is: "  + searchedPatient);
    }

    public void displayAppointmentById(){
        System.out.println("Enter the appointment ID:");
        Scanner scanner = new Scanner(System.in);
        int appointmentID = scanner.nextInt();
        try {
            Appointment searchedAppointment = appointmentService.getAppointmentByID(appointmentID);
            if (searchedAppointment == null)
                System.out.println("Appointment not found!");
            else
                System.out.println("The appointment with the id " + appointmentID + " is: " + searchedAppointment);
        }
        catch(ExceptionRepository displayAppointmentByIDFunctionalityException){
            System.out.println(displayAppointmentByIDFunctionalityException.getExceptionMessage());
        }
    }

    public void displayFilteredAppointmentByPatientID(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the ID of the patient you want to see appointments for:");
        int patientID = scanner.nextInt();
        FilterAppointmentByPatientID filterAppointmentByPatientID = new FilterAppointmentByPatientID(patientID);
        System.out.println("The patient has the following appointments: " + appointmentService.getFilteredAppointmentByCriteria(filterAppointmentByPatientID));
    }

    public void displayFilteredAppointmentByTodayDate(){
        FilterAppointmentByTodayDate filterAppointmentByTodayDate = new FilterAppointmentByTodayDate();
        System.out.println("Today's appointments are: " + appointmentService.getFilteredAppointmentByCriteria(filterAppointmentByTodayDate));
    }
    public void printMenu(){
        System.out.println("Options: ");
        System.out.println(Constants.DISPLAY_PATIENT_LIST + ". Display the patient list.");
        System.out.println(Constants.ADD_PATIENT + ". Add a Patient.");
        System.out.println(Constants.UPDATE_PATIENT + ". Update a Patient.");
        System.out.println(Constants.DELETE_PATIENT + ". Delete a Patient.");
        System.out.println(Constants.DISPLAY_PATIENT_BY_ID + ". Display a patient given the ID.");
        System.out.println(Constants.DISPLAY_APPOINTMENT_LIST + ". Display the appointment list.");
        System.out.println(Constants.ADD_APPOINTMENT + ". Make a new appointment.");
        System.out.println(Constants.UPDATE_APPOINTMENT + ". Update an appointment.");
        System.out.println(Constants.DELETE_APPOINTMENT + ". Cancel an appointment.");
        System.out.println(Constants.DISPLAY_APPOINTMENT_BY_ID + ". Display an appointment given the ID.");
        System.out.println(Constants.DISPLAY_APPOINTMENTS_OF_PATIENT + ". Display all appointments of a patient given their ID.");
        System.out.println(Constants.DISPLAY_APPOINTMENTS_OF_CURRENT_DAY + ". Display all appointments made today.");
        System.out.println(Constants.EXIT + ". Exit.");
    }

    public void run(){
        printMenu();
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter option:");
        int optionNumber = scanner.nextInt();
        while(true){
            switch(optionNumber){
                case Constants.DISPLAY_PATIENT_LIST:
                    this.displayAllPatients();
                    break;
                case Constants.ADD_PATIENT:
                    this.addPatient();
                    break;
                case Constants.UPDATE_PATIENT:
                    this.updatePatientById();
                    break;
                case  Constants.DELETE_PATIENT:
                    this.deletePatientById();
                    break;
                case Constants.DISPLAY_PATIENT_BY_ID:
                    this.displayPatientById();
                    break;
                case Constants.DISPLAY_APPOINTMENT_LIST:
                    this.displayAllAppointments();
                    break;
                case Constants.ADD_APPOINTMENT:
                    this.addAppointment();
                    break;
                case Constants.UPDATE_APPOINTMENT:
                    this.updateAppointmentById();
                    break;
                case Constants.DELETE_APPOINTMENT:
                    this.deleteAppointmentById();
                    break;
                case Constants.DISPLAY_APPOINTMENT_BY_ID:
                    this.displayAppointmentById();
                    break;
                case Constants.DISPLAY_APPOINTMENTS_OF_PATIENT:
                    this.displayFilteredAppointmentByPatientID();
                    break;
                case Constants.DISPLAY_APPOINTMENTS_OF_CURRENT_DAY:
                    this.displayFilteredAppointmentByTodayDate();
                    break;
                case Constants.EXIT:
                    System.out.println("Exiting...");
                    System.exit(0);
                default:
                    System.out.println("Invalid option!");
                    break;
            }
            System.out.println("Select another option:");
            optionNumber = scanner.nextInt();
        }
    }
}
