package cl.duoc.complejoeltercertiempo.modelo;

public class ReservaFutbol extends Reserva {
    private boolean incluyeArbitro;
    private static final double VALOR_HORA = 25000;
    private static final double COSTO_ARBITRO = 15000;

    public ReservaFutbol(int id, String rut, String nombre, int cancha, int horas, boolean incluyeArbitro) {
        super(id, rut, nombre, cancha, horas);
        this.incluyeArbitro = incluyeArbitro;
    }

    @Override
    public double calcularCostoTotal() {
        double total = getHoras() * VALOR_HORA;
        if (incluyeArbitro) {
            total += COSTO_ARBITRO;
        }
        return total;
    }

    @Override
    public String getTipoCancha() {
        return "Fútbol";
    }

    @Override
    public String getDetalleExtra() {
        return incluyeArbitro ? "Con Árbitro" : "Sin Árbitro";
    }

    public boolean isIncluyeArbitro() { return incluyeArbitro; }
}