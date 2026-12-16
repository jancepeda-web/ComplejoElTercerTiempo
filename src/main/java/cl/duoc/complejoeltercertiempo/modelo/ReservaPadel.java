package cl.duoc.complejoeltercertiempo.modelo;

public class ReservaPadel extends Reserva {
    private int cantidadPalasAlquiladas;
    private static final double VALOR_HORA = 18000;
    private static final double VALOR_PALA = 3000;

    public ReservaPadel(int id, String rut, String nombre, int cancha, int horas, int cantidadPalas) {
        super(id, rut, nombre, cancha, horas);
        this.cantidadPalasAlquiladas = cantidadPalas;
    }

    @Override
    public double calcularCostoTotal() {
        return (getHoras() * VALOR_HORA) + (cantidadPalasAlquiladas * VALOR_PALA);
    }

    @Override
    public String getTipoCancha() {
        return "Pádel";
    }

    @Override
    public String getDetalleExtra() {
        return cantidadPalasAlquiladas + " palas";
    }

    public int getCantidadPalasAlquiladas() { return cantidadPalasAlquiladas; }
}