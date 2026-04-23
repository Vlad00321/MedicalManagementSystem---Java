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

public class UpdatePatientController {
    private PatientService patientService;
    private Integer selectedPatientId;
    private Stage updateDialogue;


    public UpdatePatientController() {
    }

    public void setPatientService(PatientService patientService) {
        this.patientService = patientService;
    }

    public void setSelectedPatientId(Integer selectedPatientId) {
        this.selectedPatientId = selectedPatientId;
    }

    public void setUpdateDialogue(Stage updateDialogue) {
        this.updateDialogue = updateDialogue;
    }

    @FXML
    private Button cancelUpdateButton;

    @FXML
    private Button confirmUpdateButton;

    @FXML
    private Label newPatientEmailLabel;

    @FXML
    private Label newPatientNameLabel;

    @FXML
    private Label newTelephoneNumberLabel;

    @FXML
    private TextField updatedPatientEmailTextField;

    @FXML
    private TextField updatedPatientNameTextField;

    @FXML
    private TextField updatedTelephoneNumberTextField;

    @FXML
    void cancelUpdateButtonHandler(ActionEvent event) {
        updateDialogue.close();
    }

    @FXML
    void confirmUpdateButtonHandler(ActionEvent event) {
        try {
            this.patientService.updatePatientById(this.selectedPatientId, updatedPatientNameTextField.getText(), updatedPatientEmailTextField.getText(), updatedTelephoneNumberTextField.getText());
            updateDialogue.close();
        } catch (ExceptionRepository updateException) {
            Alert updateAlert = new Alert(Alert.AlertType.ERROR);
            updateAlert.setContentText(updateException.getExceptionMessage());
            updateAlert.showAndWait();
        }
    }
}
