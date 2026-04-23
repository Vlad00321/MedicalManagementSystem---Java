package gui;

import domain.Patient;
import gui.appointment_resources.controller.MainAppointmentController;
import gui.patient_resources.controller.MainPatientController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.stage.Stage;
import main.Main;
import repository.IRepository;
import repository.patient_repository.PatientRepository;
import service.AppointmentService;
import service.PatientService;

public class GUI extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader patientLoader = new FXMLLoader(getClass().getResource("patient_resources/view/mainPatientView.fxml"));
        IRepository<Integer, Patient> patientRepository = Main.createPatientRepository();
        patientLoader.setController(new MainPatientController(new PatientService(patientRepository)));
        FXMLLoader appointmentLoader = new FXMLLoader(getClass().getResource("appointment_resources/view/mainAppointmentView.fxml"));
        appointmentLoader.setController(new MainAppointmentController(new AppointmentService(Main.createAppointmentRepository(),patientRepository)));
        Parent appointmentView = appointmentLoader.load();
        Parent patientView = patientLoader.load();
        TabPane mainTab = new TabPane();
        Tab patientTab = new Tab("Patients", patientView);
        Tab appointmentTab = new Tab("Appointments", appointmentView);
        patientTab.setClosable(false);
        appointmentTab.setClosable(false);
        mainTab.getTabs().addAll(patientTab,appointmentTab);
        Scene scene = new Scene(mainTab, 600, 400);
        stage.setScene(scene);
        stage.show();


//
//        IRepository<Integer, Patient> patientRepository = Main.createPatientRepository();
//        PatientService patientService = new PatientService(patientRepository);
//        MainPatientController patientController = new MainPatientController(patientService);
//        patientLoader.setController(patientController);
//        Scene scene = new Scene(patientLoader.load());
//        stage.setTitle("Patient application");
//        stage.setScene(scene);
//        stage.show();
    }
    public static void main(String[] args){
        launch(args);
    }
}