package cl.duoc.complejoeltercertiempo.controlador;

import cl.duoc.complejoeltercertiempo.excepcion.ValidacionException;
import cl.duoc.complejoeltercertiempo.modelo.Reserva;
import cl.duoc.complejoeltercertiempo.modelo.ReservaFutbol;
import cl.duoc.complejoeltercertiempo.modelo.ReservaPadel;
import cl.duoc.complejoeltercertiempo.repository.ReservaRepository;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

import java.sql.SQLException;

public class EditarController {

    @FXML private Label lblTitulo;
    @FXML private TextField txtRut;
    @FXML private TextField txtNombre;
    @FXML private Spinner<Integer> spCancha;
    @FXML private Spinner<Integer> spHoras;
    @FXML private CheckBox chkArbitro;
    @FXML private HBox boxPalas;
    @FXML private Spinner<Integer> spPalas;

    private Reserva reservaOriginal;
    private final ReservaRepository repository = new ReservaRepository();
    private boolean guardadoExitoso = false;

    @FXML
    public void initialize() {
        spCancha.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 10, 1));
        spHoras.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 5, 1));
        spPalas.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 4, 0));
    }

    public void cargarReserva(Reserva reserva) {
        this.reservaOriginal = reserva;
        lblTitulo.setText("Editando Reserva #" + reserva.getId() + " (" + reserva.getTipoCancha() + ")");
        txtRut.setText(reserva.getRutCliente());
        txtNombre.setText(reserva.getNombreCliente());
        spCancha.getValueFactory().setValue(reserva.getNumeroCancha());
        spHoras.getValueFactory().setValue(reserva.getHoras());

        if (reserva instanceof ReservaFutbol futbol) {
            chkArbitro.setVisible(true);
            chkArbitro.setManaged(true);
            chkArbitro.setSelected(futbol.isIncluyeArbitro());
            boxPalas.setVisible(false);
            boxPalas.setManaged(false);
        } else if (reserva instanceof ReservaPadel padel) {
            chkArbitro.setVisible(false);
            chkArbitro.setManaged(false);
            boxPalas.setVisible(true);
            boxPalas.setManaged(true);
            spPalas.getValueFactory().setValue(padel.getCantidadPalasAlquiladas());
        }
    }

    public boolean isGuardadoExitoso() {
        return guardadoExitoso;
    }

    @FXML
    private void onGuardarCambios() {
        try {
            String rut = txtRut.getText().trim();
            String nombre = txtNombre.getText().trim();
            int cancha = spCancha.getValue();
            int horas = spHoras.getValue();

            Reserva actualizada;
            if (reservaOriginal instanceof ReservaFutbol) {
                actualizada = new ReservaFutbol(reservaOriginal.getId(), rut, nombre, cancha, horas, chkArbitro.isSelected());
            } else {
                actualizada = new ReservaPadel(reservaOriginal.getId(), rut, nombre, cancha, horas, spPalas.getValue());
            }

            repository.actualizarReserva(actualizada);
            guardadoExitoso = true;
            cerrarVentana();
        } catch (ValidacionException e) {
            mostrarAlerta(Alert.AlertType.WARNING, "Validación", e.getMessage());
        } catch (SQLException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error SQL", "No se pudo actualizar: " + e.getMessage());
        }
    }

    @FXML
    private void onCancelar() {
        cerrarVentana();
    }

    private void cerrarVentana() {
        Stage stage = (Stage) txtRut.getScene().getWindow();
        stage.close();
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}