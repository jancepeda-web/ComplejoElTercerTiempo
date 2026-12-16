package cl.duoc.complejoeltercertiempo.controlador;

import cl.duoc.complejoeltercertiempo.excepcion.ValidacionException;
import cl.duoc.complejoeltercertiempo.modelo.Reserva;
import cl.duoc.complejoeltercertiempo.modelo.ReservaFutbol;
import cl.duoc.complejoeltercertiempo.modelo.ReservaPadel;
import cl.duoc.complejoeltercertiempo.repository.ReservaRepository;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.SQLException;

public class MainController {

    @FXML private TextField txtRut;
    @FXML private TextField txtNombre;
    @FXML private ComboBox<String> cmbTipoCancha;
    @FXML private Spinner<Integer> spCancha;
    @FXML private Spinner<Integer> spHoras;
    @FXML private CheckBox chkArbitro;
    @FXML private Spinner<Integer> spPalas;
    @FXML private TextField txtBuscar;

    @FXML private TableView<Reserva> tablaReservas;
    @FXML private TableColumn<Reserva, Integer> colId;
    @FXML private TableColumn<Reserva, String> colRut;
    @FXML private TableColumn<Reserva, String> colNombre;
    @FXML private TableColumn<Reserva, String> colTipo;
    @FXML private TableColumn<Reserva, Integer> colCancha;
    @FXML private TableColumn<Reserva, Integer> colHoras;
    @FXML private TableColumn<Reserva, String> colExtra;
    @FXML private TableColumn<Reserva, Double> colTotal;

    private final ReservaRepository repository = new ReservaRepository();
    private final ObservableList<Reserva> listaMaestra = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        cmbTipoCancha.setItems(FXCollections.observableArrayList("Fútbol", "Pádel"));
        cmbTipoCancha.setValue("Fútbol");

        spCancha.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 10, 1));
        spHoras.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 5, 1));
        spPalas.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 4, 0));
        spPalas.setDisable(true);

        colId.setCellValueFactory(d -> new SimpleIntegerProperty(d.getValue().getId()).asObject());
        colRut.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getRutCliente()));
        colNombre.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getNombreCliente()));
        colTipo.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getTipoCancha()));
        colCancha.setCellValueFactory(d -> new SimpleIntegerProperty(d.getValue().getNumeroCancha()).asObject());
        colHoras.setCellValueFactory(d -> new SimpleIntegerProperty(d.getValue().getHoras()).asObject());
        colExtra.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getDetalleExtra()));
        colTotal.setCellValueFactory(d -> new SimpleDoubleProperty(d.getValue().calcularCostoTotal()).asObject());

        configurarFiltroTiempoReal();
        cargarDatos();
    }

    private void configurarFiltroTiempoReal() {
        FilteredList<Reserva> listaFiltrada = new FilteredList<>(listaMaestra, p -> true);
        txtBuscar.textProperty().addListener((obs, oldVal, newVal) -> {
            listaFiltrada.setPredicate(reserva -> {
                if (newVal == null || newVal.isBlank()) return true;
                String filtro = newVal.toLowerCase();
                return reserva.getRutCliente().toLowerCase().contains(filtro)
                        || reserva.getNombreCliente().toLowerCase().contains(filtro)
                        || reserva.getTipoCancha().toLowerCase().contains(filtro);
            });
        });
        tablaReservas.setItems(listaFiltrada);
    }

    private void cargarDatos() {
        try {
            listaMaestra.setAll(repository.obtenerTodas());
        } catch (SQLException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de Base de Datos", "No se pudieron cargar los registros: " + e.getMessage());
        }
    }

    @FXML
    private void onCambioDeporte() {
        boolean esFutbol = "Fútbol".equals(cmbTipoCancha.getValue());
        chkArbitro.setDisable(!esFutbol);
        spPalas.setDisable(esFutbol);
    }

    @FXML
    private void onGuardarReserva() {
        try {
            String rut = txtRut.getText().trim();
            String nombre = txtNombre.getText().trim();
            int cancha = spCancha.getValue();
            int horas = spHoras.getValue();

            Reserva nueva;
            if ("Fútbol".equals(cmbTipoCancha.getValue())) {
                nueva = new ReservaFutbol(0, rut, nombre, cancha, horas, chkArbitro.isSelected());
            } else {
                nueva = new ReservaPadel(0, rut, nombre, cancha, horas, spPalas.getValue());
            }

            repository.registrarReserva(nueva);
            limpiarFormulario();
            cargarDatos();
            mostrarAlerta(Alert.AlertType.INFORMATION, "Éxito", "Reserva registrada correctamente.");
        } catch (ValidacionException e) {
            mostrarAlerta(Alert.AlertType.WARNING, "Validación", e.getMessage());
        } catch (SQLException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error SQL", "Error al guardar: " + e.getMessage());
        }
    }

    @FXML
    private void onEditarReserva() {
        Reserva seleccionada = tablaReservas.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Atención", "Selecciona una reserva de la tabla para editar.");
            return;
        }
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/cl/duoc/complejoeltercertiempo/vista/EditarView.fxml")
            );
            Parent root = loader.load();

            EditarController controller = loader.getController();
            controller.cargarReserva(seleccionada);

            Stage modal = new Stage();
            modal.setTitle("Editar Reserva");
            modal.initModality(Modality.APPLICATION_MODAL);
            modal.setScene(new Scene(root, 380, 320));
            modal.showAndWait();

            if (controller.isGuardadoExitoso()) {
                cargarDatos();
            }
        } catch (IOException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de Vista", "No se pudo abrir la ventana de edición: " + e.getMessage());
        }
    }

    @FXML
    private void onEliminarReserva() {
        Reserva seleccionada = tablaReservas.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Atención", "Selecciona una reserva de la tabla para eliminar.");
            return;
        }
        try {
            repository.eliminarReserva(seleccionada.getId());
            cargarDatos();
        } catch (SQLException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error SQL", "No se pudo eliminar: " + e.getMessage());
        }
    }

    private void limpiarFormulario() {
        txtRut.clear();
        txtNombre.clear();
        chkArbitro.setSelected(false);
        spPalas.getValueFactory().setValue(0);
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}