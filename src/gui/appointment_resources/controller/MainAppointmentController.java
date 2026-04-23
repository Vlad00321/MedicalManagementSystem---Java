package gui.appointment_resources.controller;

import domain.Appointment;
import filter.AbstractFilter;
import filter.FilterAppointmentByPatientID;
import filter.FilterAppointmentByTodayDate;
import javafx.beans.binding.Bindings;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import repository.ExceptionRepository;
import service.AppointmentService;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class MainAppointmentController {
    private AppointmentService appointmentService;

    public MainAppointmentController(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    @FXML
    private TableColumn<Appointment, LocalDateTime> appointmentDateColumn;

    @FXML
    private TableColumn<Appointment, Integer> appointmentIDColumn;

    @FXML
    private TableView<Appointment> appointmentTableView;

    @FXML
    private TableColumn<Appointment, Integer> patientIDColumn;

    @FXML
    private Button filterAppointmentsButton;

    @FXML
    private CheckBox patientIDFilterCheckBox;

    @FXML
    private CheckBox todayAppointmentsCheckBox;

    @FXML
    private TextField patientIDFilterTextField;

    @FXML
    private Button clearFiltersButton;

    @FXML
    private Button undoAppointmentActionButton;

    @FXML
    private Button redoAppointmentActionButton;

    @FXML
    void undoAppointmentActionButtonHandler(){
        appointmentService.undo();
        this.populateTable();
        updateUndoRedoButtons();
    }

    @FXML
    void redoAppointmentActionButtonHandler(){
        appointmentService.redo();
        this.populateTable();
        updateUndoRedoButtons();
    }

    @FXML
    void addAppointmentButtonHandler(ActionEvent addEvent) {
        try{
            FXMLLoader addAppointmentLoader = new FXMLLoader(getClass().getResource("../view/addAppointmentView.fxml"));
            AddAppointmentController addAppointmentController = new AddAppointmentController();
            addAppointmentController.setAppointmentService(this.appointmentService);
            addAppointmentLoader.setController(addAppointmentController);
            Parent root = addAppointmentLoader.load();
            Stage addStage = new Stage();
            addAppointmentController.setAddDialogue(addStage);
            addStage.setTitle("Add Appointment");
            addStage.setScene(new Scene(root));
            addStage.showAndWait();
            this.populateTable();
            updateUndoRedoButtons();

        } catch (IOException ioException) {
            Alert ioAlert = new Alert(Alert.AlertType.ERROR);
            ioAlert.setContentText(ioException.getMessage());
            ioAlert.showAndWait();
        }
    }

    @FXML
    void deleteAppointmentButtonHandler(ActionEvent deleteEvent) {
        Appointment selectedAppointment = this.appointmentTableView.getSelectionModel().getSelectedItem();
        if(selectedAppointment == null){
            Alert notFound = new Alert(Alert.AlertType.ERROR);
            notFound.setContentText("Please select an appointment first");
            notFound.showAndWait();
        }
        try{
            this.appointmentService.deleteAppointmentByID(selectedAppointment.getId());
            this.populateTable();
            updateUndoRedoButtons();

        } catch (ExceptionRepository deleteException) {
            Alert deleteAlert = new Alert(Alert.AlertType.ERROR);
            deleteAlert.setContentText(deleteException.getExceptionMessage());
            deleteAlert.showAndWait();
        }
    }

    @FXML
    void updateAppointmentButtonHandler(ActionEvent updateEvent){
        Appointment selectedAppointment = this.appointmentTableView.getSelectionModel().getSelectedItem();
        if(selectedAppointment == null){
            Alert updateAlert = new Alert(Alert.AlertType.ERROR);
            updateAlert.setContentText("Please select an appointment first.");
            updateAlert.showAndWait();
        }
        try{
            FXMLLoader updateAppointmentLoader = new FXMLLoader(getClass().getResource("../view/updateAppointmentView.fxml"));
            UpdateAppointmentController updateAppointmentController = new UpdateAppointmentController();
            updateAppointmentController.setAppointmentService(this.appointmentService);
            updateAppointmentController.setSelectedAppointmentID(selectedAppointment.getId());
            updateAppointmentLoader.setController(updateAppointmentController);
            Parent root = updateAppointmentLoader.load();
            Stage updateStage = new Stage();
            updateAppointmentController.setUpdateDialogue(updateStage);
            updateStage.setTitle("Update Appointment");
            updateStage.setScene(new Scene(root));
            updateStage.showAndWait();
            this.populateTable();
            updateUndoRedoButtons();
        } catch (IOException ioException) {
            Alert ioAlert = new Alert(Alert.AlertType.ERROR);
            ioAlert.setContentText(ioException.getMessage());
            ioAlert.showAndWait();
        }
    }

    @FXML
    void applyFilterButtonHandler(ActionEvent filterEvent) {
        List<Appointment> appointmentList = new ArrayList<>();
        for(Appointment appointment:this.appointmentService.getAllAppointments())
            appointmentList.add(appointment);
        List<AbstractFilter<Appointment>> activeFilters = new ArrayList<>();
        if(todayAppointmentsCheckBox.isSelected())
            activeFilters.add(new FilterAppointmentByTodayDate());
        if(patientIDFilterCheckBox.isSelected() && !patientIDFilterTextField.getText().isEmpty()) {
            try {
                activeFilters.add(new FilterAppointmentByPatientID(Integer.parseInt(patientIDFilterTextField.getText())));
            } catch (NumberFormatException formatException) {
                Alert formatAlert = new Alert(Alert.AlertType.ERROR);
                formatAlert.setContentText(formatException.getMessage());
                formatAlert.showAndWait();
            }
        }
        List<Appointment> filteredAppointments = appointmentList;
        for(AbstractFilter<Appointment> filter:activeFilters) {
            List<Appointment> auxiliaryFilteredAppointments = new ArrayList<>();
            for (Appointment appointment : filteredAppointments)
                if (filter.accept(appointment)) auxiliaryFilteredAppointments.add(appointment);
            filteredAppointments = auxiliaryFilteredAppointments;
        }
        appointmentTableView.getItems().setAll(filteredAppointments);
        clearFiltersButton.setVisible(true);
        clearFiltersButton.setManaged(true);
    }

    @FXML
    private void clearFiltersButtonHandler(){
        patientIDFilterCheckBox.setSelected(false);
        todayAppointmentsCheckBox.setSelected(false);
        patientIDFilterTextField.clear();
        populateTable();
        clearFiltersButton.setVisible(false);
        clearFiltersButton.setManaged(false);
    }

    public void initialize(){
        //https://docs.oracle.com/javafx/2/api/javafx/beans/binding/Bindings.html
        this.setColumns();
        this.populateTable();
        filterAppointmentsButton.disableProperty().bind(
                Bindings.createBooleanBinding(()->{
                    if(todayAppointmentsCheckBox.isSelected())
                        return false;
                    if(patientIDFilterCheckBox.isSelected())
                        return patientIDFilterTextField.getText().trim().isEmpty();
                    return true;
        },todayAppointmentsCheckBox.selectedProperty(),patientIDFilterCheckBox.selectedProperty(),patientIDFilterTextField.textProperty())
        );
        clearFiltersButton.setVisible(false);
        clearFiltersButton.setManaged(false);
        updateUndoRedoButtons();
    }

    private void updateUndoRedoButtons() {
        undoAppointmentActionButton.setDisable(!appointmentService.canUndo());
        redoAppointmentActionButton.setDisable(!appointmentService.canRedo());
    }

    private void setColumns(){
        this.appointmentIDColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        this.patientIDColumn.setCellValueFactory(new PropertyValueFactory<>("patientId"));
        this.appointmentDateColumn.setCellValueFactory(new PropertyValueFactory<>("dateOfAppointment"));
        this.appointmentDateColumn.setCellFactory(column ->{
            return new TableCell<Appointment,LocalDateTime>() {
                private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
                @Override
                protected void updateItem(LocalDateTime dateOfAppointment, boolean empty){
                    super.updateItem(dateOfAppointment,empty);
                    if(empty || dateOfAppointment == null)setText(null);
                    else setText(dateOfAppointment.format(formatter));
                }
            };
        });
    }

    private void populateTable(){
        Iterable<Appointment> appointmentIterable = this.appointmentService.getAllAppointments();
        List<Appointment> appointmentList = new ArrayList<>();
        for(Appointment appointment:appointmentIterable)
            appointmentList.add(appointment);
        appointmentTableView.getItems().setAll(appointmentList);
    }
}
