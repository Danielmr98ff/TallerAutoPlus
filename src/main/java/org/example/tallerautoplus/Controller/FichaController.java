package org.example.tallerautoplus.Controller;

import java.time.LocalDate;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import org.example.tallerautoplus.Reparacion;
import org.example.tallerautoplus.Vehiculo;

public class FichaController {

    @FXML
    private Label lblAlumno;

    @FXML
    private Label lblDatosVehiculo;

    @FXML
    private TableView<Reparacion> tablaReparaciones;

    @FXML
    private TableColumn<Reparacion, LocalDate> colFecha;

    @FXML
    private TableColumn<Reparacion, String> colMotivo;

    @FXML
    private TableColumn<Reparacion, Double> colImporte;

    @FXML
    private DatePicker dpFechaReparacion;

    @FXML
    private TextField txtMotivo;

    @FXML
    private TextField txtImporte;

    @FXML
    private Label lblNumReparaciones;

    @FXML
    private Label lblCosteTotal;

    private Vehiculo vehiculoActual;

    @FXML
    private void initialize() {
        colFecha.setCellValueFactory(new PropertyValueFactory<>("fecha"));
        colMotivo.setCellValueFactory(new PropertyValueFactory<>("motivo"));
        colImporte.setCellValueFactory(new PropertyValueFactory<>("importe"));
        dpFechaReparacion.setValue(LocalDate.now());
    }

    public void setVehiculo(Vehiculo vehiculo) {
        this.vehiculoActual = vehiculo;
        lblDatosVehiculo.setText(
                "Matrícula: " + vehiculo.getMatricula() +
                        " | Tipo: " + vehiculo.getTipo() +
                        " | Fecha matriculación: " + vehiculo.getFechaMatriculacion() +
                        " | Propietario: " + vehiculo.getPropietario() +
                        " | Teléfono: " + vehiculo.getTelefono()
        );
        tablaReparaciones.setItems(vehiculo.getReparaciones());
        actualizarTotales();
    }

    @FXML
    private void registrarReparacion(ActionEvent event) {
        LocalDate fecha = dpFechaReparacion.getValue();
        String motivo = txtMotivo.getText() == null ? "" : txtMotivo.getText().trim();
        String textoImporte = txtImporte.getText() == null ? "" : txtImporte.getText().trim();

        if (fecha == null || motivo.isEmpty() || textoImporte.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText(null);
            alert.setContentText("Completa fecha, motivo e importe.");
            alert.showAndWait();
            return;
        }

        double importe = Double.parseDouble(textoImporte);
        if (importe <= 0) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText(null);
            alert.setContentText("El importe debe ser un número positivo.");
            alert.showAndWait();
            return;
        }

        Reparacion nueva = new Reparacion(fecha, motivo, importe);
        vehiculoActual.getReparaciones().add(nueva);

        txtMotivo.clear();
        txtImporte.clear();
        actualizarTotales();
    }

    private void actualizarTotales() {
        int num = vehiculoActual.getReparaciones().size();
        double total = vehiculoActual.getTotalFacturado();
        lblNumReparaciones.setText("Número de reparaciones: " + num);
        lblCosteTotal.setText("Coste total: " + String.format("%.2f €", total));
    }

    @FXML
    private void cerrar(ActionEvent event) {
        Stage stage = (Stage) lblDatosVehiculo.getScene().getWindow();
        stage.close();
    }
}