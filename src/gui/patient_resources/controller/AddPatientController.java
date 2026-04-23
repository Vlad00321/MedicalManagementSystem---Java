package gui.patient_resources.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import repository.ExceptionRepository;
import service.PatientService;

public class AddPatientController {
    private PatientService patientService;
    private Stage addDialogue;

    public AddPatientController() {
    }

    public void setAddDialogue(Stage addDialogue) {
        this.addDialogue = addDialogue;
    }

    public void setPatientService(PatientService patientService) {
        this.patientService = patientService;
    }

    @FXML
    private TextField patientTelephoneNumberTextField;

    @FXML
    private Button okButton;

    @FXML
    private Label patientEmailLabel;

    @FXML
    private TextField patientEmailTextField;

    @FXML
    private Label patientIDLabel;

    @FXML
    private TextField patientIDTextField;

    @FXML
    private Label patientNameLabel;

    @FXML
    private TextField patientNameTextField;

    @FXML
    private Label patientTelephoneNumberLabel;

    @FXML
    private void confirmAdditionButtonHandler(ActionEvent confirmAddEvent){
        int id = Integer.parseInt(this.patientIDTextField.getText());
        String name = this.patientNameTextField.getText();
        String email = this.patientEmailTextField.getText();
        String telephoneNumber = this.patientTelephoneNumberTextField.getText();
        try{
            this.patientService.addPatient(id,name,email,telephoneNumber);
        }catch(ExceptionRepository addException) {
            Alert addAlert = new Alert(Alert.AlertType.ERROR);
            addAlert.setContentText(addException.getExceptionMessage());
            addAlert.showAndWait();
        }
        addDialogue.close();
    }

    @FXML
    private void cancelAdditionButtonHandler(ActionEvent cancelAddEvent){
        addDialogue.close();
    }
}
