package gui.appointment_resources.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import repository.ExceptionRepository;
import service.AppointmentService;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class AddAppointmentController {
    private AppointmentService appointmentService;
    private Stage addDialogue;

    public AddAppointmentController() {
    }

    public void setAddDialogue(Stage addDialogue) {
        this.addDialogue = addDialogue;
    }

    public void setAppointmentService(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    @FXML
    private Label appointmentIDLabel;

    @FXML
    private TextField appointmentIDTextField;

    @FXML
    private Label dateOfAppointmentLabel;

    @FXML
    private TextField dateOfAppointmentTextField;

    @FXML
    private TextField patientIDTextField;

    @FXML
    private Label patientIDlabel;

    @FXML
    void cancelAdditionButtonHandler(ActionEvent event) {
        addDialogue.close();
    }

    @FXML
    void confirmAdditionButtonHandler(ActionEvent event) {
        int id = Integer.parseInt(this.appointmentIDTextField.getText());
        int patientId = Integer.parseInt(this.patientIDTextField.getText());
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        LocalDateTime dateOfAppointment = LocalDateTime.parse(this.dateOfAppointmentTextField.getText(),formatter);
        try{
            this.appointmentService.addAppointment(id,patientId,dateOfAppointment);
        } catch (ExceptionRepository addException) {
            Alert addAlert = new Alert(Alert.AlertType.ERROR);
            addAlert.setContentText(addException.getExceptionMessage());
            addAlert.showAndWait();
        }
        addDialogue.close();
    }
}
