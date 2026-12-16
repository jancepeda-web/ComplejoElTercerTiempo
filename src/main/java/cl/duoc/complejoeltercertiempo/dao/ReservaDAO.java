package cl.duoc.complejoeltercertiempo.dao;

import cl.duoc.complejoeltercertiempo.modelo.Reserva;
import java.sql.SQLException;
import java.util.List;

public interface ReservaDAO {
    boolean insertar(Reserva reserva) throws SQLException;
    List<Reserva> listarTodas() throws SQLException;
    boolean actualizar(Reserva reserva) throws SQLException;
    boolean eliminar(int id) throws SQLException;
}