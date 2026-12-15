package org.example.tallerautoplus.Controller;

import java.io.IOException;
import java.util.Optional;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.stage.Modality;
import javafx.stage.Stage;
import org.example.tallerautoplus.TallerService;
import org.example.tallerautoplus.Vehiculo;

public class PrincipalController {

    @FXML
    private Label lblAlumno;

    @FXML
    private TextField txtBuscarMatricula;

    @FXML
    private ChoiceBox<String> cbFiltroTipo;

    @FXML
    private TableView<Vehiculo> tablaVehiculos;

    @FXML
    private TableColumn<Vehiculo, String> colMatricula;

    @FXML
    private TableColumn<Vehiculo, String> colTipo;

    @FXML
    private TableColumn<Vehiculo, String> colPropietario;

    @FXML
    private Label lblResumenTipos;

    @FXML
    private Label lblTotalTaller;

    private final ObservableList<Vehiculo> listadoVisible = FXCollections.observableArrayList();

    @FXML
    private void initialize() {
        colMatricula.setCellValueFactory(new PropertyValueFactory<>("matricula"));
        colTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
        colPropietario.setCellValueFactory(new PropertyValueFactory<>("propietario"));

        cbFiltroTipo.setItems(FXCollections.observableArrayList("Todos", "Turismo", "Furgoneta", "Moto"));
        cbFiltroTipo.setValue("Todos");

        txtBuscarMatricula.textProperty().addListener((obs, oldValue, newValue) -> actualizarListado());
        cbFiltroTipo.getSelectionModel().selectedItemProperty().addListener((obs, oldValue, newValue) -> actualizarListado());

        tablaVehiculos.setItems(listadoVisible);
        actualizarListado();
        actualizarResumen();
    }

    private void actualizarListado() {
        String filtroTexto = txtBuscarMatricula.getText() == null ? "" : txtBuscarMatricula.getText().trim().toLowerCase();
        String filtroTipo = cbFiltroTipo.getValue();

        listadoVisible.clear();
        for (Vehiculo v : TallerService.getVehiculos()) {
            boolean coincideMatricula = filtroTexto.isEmpty() || v.getMatricula().toLowerCase().contains(filtroTexto);
            boolean coincideTipo = filtroTipo == null || "Todos".equals(filtroTipo) || v.getTipo().equalsIgnoreCase(filtroTipo);
            if (coincideMatricula && coincideTipo) {
                listadoVisible.add(v);
            }
        }
    }

    private void actualizarResumen() {
        int turismos = TallerService.contarPorTipo("Turismo");
        int furgonetas = TallerService.contarPorTipo("Furgoneta");
        int motos = TallerService.contarPorTipo("Moto");
        double total = TallerService.getTotalFacturadoTaller();

        lblResumenTipos.setText("Turismos: " + turismos + " | Furgonetas: " + furgonetas + " | Motos: " + motos);
        lblTotalTaller.setText("Total facturado: " + String.format("%.2f €", total));
    }

    @FXML
    private void eliminarVehiculo(ActionEvent event) {
        Vehiculo seleccionado = tablaVehiculos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            Alert aviso = new Alert(Alert.AlertType.WARNING);
            aviso.setTitle("Aviso");
            aviso.setHeaderText(null);
            aviso.setContentText("Selecciona un vehículo de la tabla.");
            aviso.showAndWait();
            return;
        }

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Confirmar baja");
        alert.setHeaderText(null);
        alert.setContentText("¿Desea eliminar el vehículo con matrícula " + seleccionado.getMatricula() + "?");

        ButtonType okButton = new ButtonType("Sí", ButtonBar.ButtonData.YES);
        ButtonType noButton = new ButtonType("No", ButtonBar.ButtonData.NO);
        alert.getButtonTypes().setAll(okButton, noButton);

        Optional<ButtonType> resultado = alert.showAndWait();
        if (resultado.isPresent() && resultado.get() == okButton) {
            TallerService.eliminarVehiculo(seleccionado);
            actualizarListado();
            actualizarResumen();
        }
    }

    @FXML
    private void abrirAlta(ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/tallerautoplus/view/Alta.fxml"));
        Parent root = loader.load();
        Stage ventana = new Stage();
        ventana.setTitle("Alta de vehículo");
        ventana.getIcons().add(new Image(getClass().getResource("/org/example/tallerautoplus/img/LogoTaller.png").toExternalForm()));
        ventana.initModality(Modality.WINDOW_MODAL);
        ventana.setScene(new Scene(root));
        ventana.showAndWait();

        actualizarListado();
        actualizarResumen();
    }

    @FXML
    private void abrirFicha(ActionEvent event) throws IOException {
        Vehiculo seleccionado = tablaVehiculos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            Alert aviso = new Alert(Alert.AlertType.WARNING);
            aviso.setTitle("Aviso");
            aviso.setHeaderText(null);
            aviso.setContentText("Selecciona un vehículo para ver su ficha.");
            aviso.showAndWait();
            return;
        }

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/tallerautoplus/view/Ficha.fxml"));
        Parent root = loader.load();
        FichaController controller = loader.getController();
        controller.setVehiculo(seleccionado);

        Stage ventana = new Stage();
        ventana.setTitle("Ficha de vehículo");
        ventana.getIcons().add(new Image(getClass().getResource("/org/example/tallerautoplus/img/LogoTaller.png").toExternalForm()));
        ventana.initModality(Modality.WINDOW_MODAL);
        ventana.setScene(new Scene(root));
        ventana.showAndWait();

        actualizarListado();
        actualizarResumen();
    }
}