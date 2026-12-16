package cl.duoc.complejoeltercertiempo.repository;

import cl.duoc.complejoeltercertiempo.dao.ReservaDAO;
import cl.duoc.complejoeltercertiempo.dao.ReservaDAOImpl;
import cl.duoc.complejoeltercertiempo.excepcion.ValidacionException;
import cl.duoc.complejoeltercertiempo.modelo.Reserva;

import java.sql.SQLException;
import java.util.List;

public class ReservaRepository {
    private final ReservaDAO reservaDAO;

    public ReservaRepository() {
        this.reservaDAO = new ReservaDAOImpl();
    }

    public void registrarReserva(Reserva reserva) throws ValidacionException, SQLException {
        if (reserva.getRutCliente() == null || reserva.getRutCliente().isBlank()) {
            throw new ValidacionException("El RUT del cliente es obligatorio.");
        }
        if (reserva.getNombreCliente() == null || reserva.getNombreCliente().isBlank()) {
            throw new ValidacionException("El nombre del cliente es obligatorio.");
        }
        if (reserva.getHoras() <= 0) {
            throw new ValidacionException("La cantidad de horas debe ser mayor a 0.");
        }
        reservaDAO.insertar(reserva);
    }

    public List<Reserva> obtenerTodas() throws SQLException {
        return reservaDAO.listarTodas();
    }
    public void actualizarReserva(Reserva reserva) throws ValidacionException, SQLException {
        if (reserva.getRutCliente() == null || reserva.getRutCliente().isBlank()) {
            throw new ValidacionException("El RUT del cliente es obligatorio.");
        }
        if (reserva.getNombreCliente() == null || reserva.getNombreCliente().isBlank()) {
            throw new ValidacionException("El nombre del cliente es obligatorio.");
        }
        if (reserva.getHoras() <= 0) {
            throw new ValidacionException("La cantidad de horas debe ser mayor a 0.");
        }
        reservaDAO.actualizar(reserva);
    }
    public void eliminarReserva(int id) throws SQLException {
        reservaDAO.eliminar(id);
    }
}
