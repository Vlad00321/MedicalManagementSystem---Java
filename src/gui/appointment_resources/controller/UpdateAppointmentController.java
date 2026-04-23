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

public class UpdateAppointmentController {
    private Stage updateDialogue;
    private AppointmentService appointmentService;
    private Integer selectedAppointmentID;

    public UpdateAppointmentController() {
    }

    public void setUpdateDialogue(Stage updateDialogue) {
        this.updateDialogue = updateDialogue;
    }

    public void setAppointmentService(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    public void setSelectedAppointmentID(Integer selectedAppointmentID) {
        this.selectedAppointmentID = selectedAppointmentID;
    }


    @FXML
    private Label newDateOfAppointmentLabel;

    @FXML
    private TextField updatedDateOfAppointmentTextField;

    @FXML
    private Label updatedPatientIDLabel;

    @FXML
    private TextField updatedPatientIDTextField;

    @FXML
    void cancelUpdateButtonHandler(ActionEvent event) {
        this.updateDialogue.close();
    }

    @FXML
    void confirmUpdateButtonHandler(ActionEvent event) {
        try{
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
            this.appointmentService.updateAppointmentByID(selectedAppointmentID,Integer.parseInt(updatedPatientIDTextField.getText()), LocalDateTime.parse(updatedDateOfAppointmentTextField.getText(),formatter));
        } catch (ExceptionRepository updateException) {
            Alert updateAlert = new Alert(Alert.AlertType.ERROR);
            updateAlert.setContentText(updateException.getExceptionMessage());
            updateAlert.showAndWait();
        }
        this.updateDialogue.close();
    }
}
