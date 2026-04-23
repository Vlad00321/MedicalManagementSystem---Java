package gui.patient_resources.controller;

import domain.Patient;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import repository.ExceptionRepository;
import service.PatientService;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


public class MainPatientController {
    private PatientService patientService;

    public MainPatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    public MainPatientController() {
    }

    @FXML
    private TableColumn<Patient, String> patientEmailColumn;

    @FXML
    private TableColumn<Patient, Integer> patientIDColumn;

    @FXML
    private TableColumn<Patient, String> patientNameColumn;

    @FXML
    private TableView<Patient> patientTableView;

    @FXML
    private TableColumn<Patient, String> patientTelephoneNumberColumn;

    @FXML
    private Button addPatientButton;

    @FXML
    private Button removePatientButton;

    @FXML
    private TextField patientIDTextField;

    @FXML
    private TextField patientNameTextField;

    @FXML
    private TextField patientEmailTextField;

    @FXML
    private TextField patientTelephoneNumberTextField;

    @FXML
    private Button undoPatientActionButton;

    @FXML
    private Button redoPatientActionButton;

    @FXML
    private void undoPatientActionButtonHandler(){
        patientService.undo();
        this.populateTable();
        updateUndoRedoButtons();
    }

    @FXML
    private void redoPatientActionButtonHandler(){
        patientService.redo();
        this.populateTable();
        updateUndoRedoButtons();
    }

    @FXML
    private void addPatientButtonHandler(ActionEvent addEvent) {
        try {
            FXMLLoader addPatientLoader = new FXMLLoader(getClass().getResource("../view/addPatientView.fxml"));
            AddPatientController addPatientController = new AddPatientController();
            addPatientController.setPatientService(this.patientService);
            addPatientLoader.setController(addPatientController);
            Parent root = addPatientLoader.load();
            Stage addStage = new Stage();
            addPatientController.setAddDialogue(addStage);

            addStage.setTitle("Add Patient");
            addStage.setScene(new Scene(root));
            addStage.showAndWait();
            this.populateTable();
            updateUndoRedoButtons();
        } catch (IOException invalidArgument) {
            Alert ioAlert = new Alert(Alert.AlertType.ERROR);
            ioAlert.setContentText("Could not load form: " + invalidArgument.getMessage());
            ioAlert.showAndWait();
        }
    }

    @FXML
    private void deletePatientButtonHandler(ActionEvent deleteEvent) {
        Patient selectedPatient = patientTableView.getSelectionModel().getSelectedItem();
        if (selectedPatient == null) {
            Alert deleteAlert = new Alert(Alert.AlertType.ERROR);
            deleteAlert.setContentText("Please select a patient first.");
            deleteAlert.showAndWait();
        }
        try {
            this.patientService.deletePatientById(selectedPatient.getId());
            this.populateTable();
            updateUndoRedoButtons();
        } catch (ExceptionRepository deleteException) {
            Alert deleteAlert = new Alert(Alert.AlertType.ERROR);
            deleteAlert.setContentText(deleteException.getExceptionMessage());
            deleteAlert.showAndWait();
        }
    }
  @FXML   void findPatientByNameReportHandler(ActionEvent event) {
//        TextInputDialog nameDialog = new TextInputDialog();
//        nameDialog.setTitle("Find patients by name");
//        nameDialog.setHeaderText("Enter name or part of name");
//        nameDialog.setContentText("Name");
//        Optional<String> result
   }

    @FXML
    void getPhoneByIdReportHandler(ActionEvent event) {

    }

    @FXML
    void incompleteInfoReportHandler(ActionEvent event) {

    }

    @FXML
    void patientsByDomainReportHandler(ActionEvent event) {

    }
    @FXML
    void countByFirstLetterReportHandler(ActionEvent event) {

    }
    @FXML
    private void updatePatientButtonHandler(ActionEvent action){
        Patient selectedPatient = patientTableView.getSelectionModel().getSelectedItem();
        if(selectedPatient == null){
            Alert updateAlert = new Alert(Alert.AlertType.ERROR);
            updateAlert.setContentText("Please select a patient first.");
            updateAlert.showAndWait();
            return;
        }
        try{
            FXMLLoader updatePatientLoader = new FXMLLoader(getClass().getResource("../view/updatePatientView.fxml"));
            UpdatePatientController updatePatientController = new UpdatePatientController();
            updatePatientController.setPatientService(this.patientService);
            updatePatientController.setSelectedPatientId(selectedPatient.getId());
            updatePatientLoader.setController(updatePatientController);
            Parent root = updatePatientLoader.load();
            Stage updateStage = new Stage();
            updatePatientController.setUpdateDialogue(updateStage);
            updateStage.setTitle("Update patient");
            updateStage.setScene(new Scene(root));
            updateStage.showAndWait();
            this.populateTable();
            updateUndoRedoButtons();
        } catch (IOException ioException) {
            Alert ioAlert = new Alert(Alert.AlertType.ERROR);
            ioAlert.setContentText("Could not load form" + ioException.getMessage());
            ioAlert.showAndWait();
        }

    }
    /*core stuff to do:
    -add update functionality (similar to the delete one) - DONE
    -add appointment CRUD functionality -DONE
    -add appointment filtering operations - DONE
    -make sure you add the cancel buttons, simple enough :D -DONE
    EXTRA QOL:
    -be able to switch between appointment and patient list -DONE
    -add appointment directly from the patient list
    -make the GUI look more pleasing
    BONUS POINT:
    -Undo, redo operations
    -Also for L4 make sure you add XML file parsing
     */
    public void initialize(){
        this.setColumns();
        this.populateTable();
        this.updateUndoRedoButtons();
    }
    private void updateUndoRedoButtons() {
        undoPatientActionButton.setDisable(!patientService.canUndo());
        redoPatientActionButton.setDisable(!patientService.canRedo());
    }
    private void setColumns(){
        patientIDColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        patientNameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        patientEmailColumn.setCellValueFactory(new PropertyValueFactory<>("email"));
        patientTelephoneNumberColumn.setCellValueFactory(new PropertyValueFactory<>("telephoneNumber"));
    }
    private void populateTable(){
        Iterable<Patient> patientIterable = this.patientService.getAllPatients();
        List<Patient> patientList = new ArrayList<>();
        for(Patient patient:patientIterable)patientList.add(patient);
        patientTableView.getItems().setAll(patientList);
    }
}

