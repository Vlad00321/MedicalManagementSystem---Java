package main;

import domain.Appointment;
import domain.Patient;
import repository.IRepository;
import repository.MemoryRepository;
import repository.appointment_repository.AppointmentBinaryFileRepository;
import repository.appointment_repository.AppointmentDataBaseRepository;
import repository.appointment_repository.AppointmentJsonFileRepository;
import repository.appointment_repository.AppointmentTextFileRepository;
import repository.patient_repository.PatientBinaryFileRepository;
import repository.patient_repository.PatientDataBaseRepository;
import repository.patient_repository.PatientJsonFileRepository;
import repository.patient_repository.PatientTextFileRepository;
import service.AppointmentService;
import service.PatientService;
import ui.UI;

import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static IRepository<Integer, Appointment>createAppointmentRepository(){
        IRepository<Integer, Appointment> appointmentRepository = null;
        Properties appointmentRepositoryProperties = new Properties();
        try{
            appointmentRepositoryProperties.load(new FileReader("src/repositorysettings.properties"));
            String appointmentRepositoryType = appointmentRepositoryProperties.getProperty("AppointmentRepositoryType");
            String appointmentRepositoryPath = appointmentRepositoryProperties.getProperty("AppointmentRepositoryPath");

            if(appointmentRepositoryType.equals("Memory")){
                appointmentRepository = new MemoryRepository<>();
            }
            if(appointmentRepositoryType.equals("csv")){
                appointmentRepository = new AppointmentTextFileRepository(appointmentRepositoryPath);
            }
            if(appointmentRepositoryType.equals("binary")){
                appointmentRepository = new AppointmentBinaryFileRepository(appointmentRepositoryPath);
            }
            if(appointmentRepositoryType.equals("db")){
                appointmentRepository = new AppointmentDataBaseRepository(appointmentRepositoryPath);
            }
            if(appointmentRepositoryType.equals("json")){
                appointmentRepository = new AppointmentJsonFileRepository(appointmentRepositoryPath);
            }
        }
        catch(IOException e){
            throw new RuntimeException(e);
        }
        return appointmentRepository;
    }

    public static IRepository<Integer, Patient>createPatientRepository(){
        IRepository<Integer, Patient> patientRepository = null;
        Properties patientRepositoryProperties = new Properties();
        try{
            patientRepositoryProperties.load(new FileReader("src/repositorysettings.properties"));
            String patientRepositoryType = patientRepositoryProperties.getProperty("PatientRepositoryType");
            String patientRepositoryPath = patientRepositoryProperties.getProperty("PatientRepositoryPath");

            if(patientRepositoryType.equals("memory")){
                patientRepository = new MemoryRepository<>();
            }
            if(patientRepositoryType.equals("csv")){
                patientRepository = new PatientTextFileRepository(patientRepositoryPath);
            }
            if(patientRepositoryType.equals("binary")){
                patientRepository = new PatientBinaryFileRepository(patientRepositoryPath);
            }
            if(patientRepositoryType.equals("db")){
                patientRepository = new PatientDataBaseRepository(patientRepositoryPath);
            }
            if(patientRepositoryType.equals("json")){
                patientRepository = new PatientJsonFileRepository(patientRepositoryPath);
            }
        }
        catch(IOException e)
        {
        throw new RuntimeException(e);
        }
        return patientRepository;
        }

    public static void main(String[] args) {
        IRepository<Integer, Patient> patientRepository1 = createPatientRepository();
        IRepository<Integer, Appointment> appointmentRepository1 = createAppointmentRepository();
//        Patient initialPatient1 = new Patient(1, "John Smith", "john.smith@medical.com", "555-0101");
//        Patient initialPatient2 = new Patient(2, "Maria Garcia", "maria.g@hospital.org", "555-0102");
//        Patient initialPatient3 = new Patient(3, "David Johnson", "david.johnson@clinic.com", "555-0103");
//        Patient initialPatient4 = new Patient(4, "Sarah Chen", "sarah.chen@healthcare.org", "555-0104");
//        Patient initialPatient5 = new Patient(5, "James Wilson", "james.wilson@gmail.com", "555-0105");
//
//        Appointment initialAppointment1 = new Appointment(1,2, LocalDateTime.now().plusHours(1));
//        Appointment initialAppointment2 = new Appointment(2,2, LocalDateTime.now().plusHours(10));
//        Appointment initialAppointment3 = new Appointment(3,3, LocalDateTime.now().minusHours(10));
//        Appointment initialAppointment4 = new Appointment(4,4, LocalDateTime.now().minusWeeks(10));
//
//
//
//        PatientRepository patientRepository1 = new PatientRepository();
//        patientRepository1.add(initialPatient1.getId(), initialPatient1);
//        patientRepository1.add(initialPatient2.getId(), initialPatient2);
//        patientRepository1.add(initialPatient3.getId(),initialPatient3);
//        patientRepository1.add(initialPatient4.getId(),initialPatient4);
//        patientRepository1.add(initialPatient5.getId(),initialPatient5);
//
        PatientService patientService1 = new PatientService(patientRepository1);
//
//        AppointmentRepository  appointmentRepository1 = new AppointmentRepository();
//        appointmentRepository1.add(initialAppointment1.getId(), initialAppointment1);
//        appointmentRepository1.add(initialAppointment2.getId(), initialAppointment2);
//        appointmentRepository1.add(initialAppointment3.getId(), initialAppointment3);
//        appointmentRepository1.add(initialAppointment4.getId(), initialAppointment4);
//
        AppointmentService appointmentService1 = new AppointmentService(appointmentRepository1, patientRepository1);

        UI ui = new UI(patientService1, appointmentService1);
        ui.run();


//    Patient patient1 = new Patient(1, "Gigel", "gigel.com", "65504");
//    Patient patient2 = new Patient(2, "Costel","costel.olx","39301");
//    Patient patient3 = new Patient(3, "Vasilel","vasile.vaslui", "92934");
//    Patient patient4 = new Patient(4, "Lel","laughout.loud","69haha");
//    Patient patient5 = new Patient(5, "Pateu" ,"bun.pateul","6321");
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
//        System.out.printf("Hello and welcome!");
//
//        for (int i = 1; i <= 5; i++) {
//            //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
//            // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
//            System.out.println("i = " + i);
//        }
    }
}