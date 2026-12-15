package org.example.tallerautoplus.Controller;

import java.time.LocalDate;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.example.tallerautoplus.TallerService;
import org.example.tallerautoplus.Vehiculo;

public class AltaController {

    @FXML
    private Label lblAlumno;

    @FXML
    private TextField txtMatricula;

    @FXML
    private ChoiceBox<String> cbTipo;

    @FXML
    private DatePicker dpFechaMatriculacion;

    @FXML
    private TextField txtPropietario;

    @FXML
    private TextField txtTelefono;

    @FXML
    private void initialize() {
        cbTipo.setItems(FXCollections.observableArrayList("Turismo", "Furgoneta", "Moto"));
        dpFechaMatriculacion.setValue(LocalDate.now());

        txtTelefono.textProperty().addListener((obs, oldValue, newValue) -> {
            if (newValue != null && !newValue.matches("\\d*")) {
                txtTelefono.setText(oldValue);
            }
        });
    }

    @FXML
    private void guardarVehiculo(ActionEvent event) {
        String matricula = txtMatricula.getText() == null ? "" : txtMatricula.getText().trim();
        String tipo = cbTipo.getValue();
        String propietario = txtPropietario.getText() == null ? "" : txtPropietario.getText().trim();
        LocalDate fecha = dpFechaMatriculacion.getValue();
        String telefono = txtTelefono.getText() == null ? "" : txtTelefono.getText().trim();

        if (matricula.isEmpty() || tipo == null || propietario.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText(null);
            alert.setContentText("Matrícula, tipo y propietario son obligatorios.");
            alert.showAndWait();
            return;
        }

        Vehiculo nuevo = new Vehiculo(matricula, tipo, fecha, propietario, telefono);
        TallerService.agregarVehiculo(nuevo);

        Stage stage = (Stage) txtMatricula.getScene().getWindow();
        stage.close();
    }

    @FXML
    private void cancelar(ActionEvent event) {
        Stage stage = (Stage) txtMatricula.getScene().getWindow();
        stage.close();
    }
}