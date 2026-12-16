package cl.duoc.complejoeltercertiempo.modelo;

public abstract class Reserva {
    private int id;
    private String rutCliente;
    private String nombreCliente;
    private int numeroCancha;
    private int horas;

    public Reserva(int id, String rutCliente, String nombreCliente, int numeroCancha, int horas) {
        this.id = id;
        this.rutCliente = rutCliente;
        this.nombreCliente = nombreCliente;
        this.numeroCancha = numeroCancha;
        this.horas = horas;
    }

    public abstract double calcularCostoTotal();
    public abstract String getTipoCancha();
    public abstract String getDetalleExtra();

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getRutCliente() { return rutCliente; }
    public void setRutCliente(String rutCliente) { this.rutCliente = rutCliente; }
    public String getNombreCliente() { return nombreCliente; }
    public void setNombreCliente(String nombreCliente) { this.nombreCliente = nombreCliente; }
    public int getNumeroCancha() { return numeroCancha; }
    public void setNumeroCancha(int numeroCancha) { this.numeroCancha = numeroCancha; }
    public int getHoras() { return horas; }
    public void setHoras(int horas) { this.horas = horas; }
}