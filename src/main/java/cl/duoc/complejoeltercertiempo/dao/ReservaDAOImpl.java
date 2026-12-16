package cl.duoc.complejoeltercertiempo.dao;

import cl.duoc.complejoeltercertiempo.conexion.ConexionDB;
import cl.duoc.complejoeltercertiempo.modelo.Reserva;
import cl.duoc.complejoeltercertiempo.modelo.ReservaFutbol;
import cl.duoc.complejoeltercertiempo.modelo.ReservaPadel;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ReservaDAOImpl implements ReservaDAO {

    @Override
    public boolean insertar(Reserva r) throws SQLException {
        String sql = "INSERT INTO reservas (rut_cliente, nombre_cliente, tipo_cancha, numero_cancha, horas, extra_especifico, costo_total) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = ConexionDB.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, r.getRutCliente());
            pstmt.setString(2, r.getNombreCliente());
            pstmt.setString(3, r.getTipoCancha());
            pstmt.setInt(4, r.getNumeroCancha());
            pstmt.setInt(5, r.getHoras());
            pstmt.setString(6, r.getDetalleExtra());
            pstmt.setDouble(7, r.calcularCostoTotal());
            return pstmt.executeUpdate() > 0;
        }
    }

    @Override
    public List<Reserva> listarTodas() throws SQLException {
        List<Reserva> lista = new ArrayList<>();
        String sql = "SELECT * FROM reservas";
        try (Connection conn = ConexionDB.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String rut = rs.getString("rut_cliente");
                String nombre = rs.getString("nombre_cliente");
                String tipo = rs.getString("tipo_cancha");
                int cancha = rs.getInt("numero_cancha");
                int horas = rs.getInt("horas");
                String extra = rs.getString("extra_especifico");

                if ("Fútbol".equalsIgnoreCase(tipo)) {
                    boolean arbitro = "Con Árbitro".equalsIgnoreCase(extra);
                    lista.add(new ReservaFutbol(id, rut, nombre, cancha, horas, arbitro));
                } else {
                    int palas = Integer.parseInt(extra.split(" ")[0]);
                    lista.add(new ReservaPadel(id, rut, nombre, cancha, horas, palas));
                }
            }
        }
        return lista;
    }
    @Override
    public boolean actualizar(Reserva r) throws SQLException {
        String sql = "UPDATE reservas SET rut_cliente = ?, nombre_cliente = ?, numero_cancha = ?, horas = ?, extra_especifico = ?, costo_total = ? WHERE id = ?";
        try (Connection conn = ConexionDB.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, r.getRutCliente());
            pstmt.setString(2, r.getNombreCliente());
            pstmt.setInt(3, r.getNumeroCancha());
            pstmt.setInt(4, r.getHoras());
            pstmt.setString(5, r.getDetalleExtra());
            pstmt.setDouble(6, r.calcularCostoTotal());
            pstmt.setInt(7, r.getId());
            return pstmt.executeUpdate() > 0;
        }
    }
    @Override
    public boolean eliminar(int id) throws SQLException {
        String sql = "DELETE FROM reservas WHERE id = ?";
        try (Connection conn = ConexionDB.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
        }
    }
}