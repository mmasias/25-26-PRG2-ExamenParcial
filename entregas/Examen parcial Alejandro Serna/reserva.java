public class reserva {
    private String nombre;
    private int numeroMesa;
    private String fecha;
    private int capacidad;

    public reserva(String nombre, int numeroMesa, String fecha, int capacidad) {
        this.nombre = nombre;
        this.numeroMesa = numeroMesa;
        this.fecha = fecha;
        this.capacidad = capacidad;
    }

    public String getNombre() {
        return nombre;
    }

    public int getNumeroMesa() {
        return numeroMesa;
    }

    public String getFecha() {
        return fecha;
    }

    public int getCapacidad() {
        return capacidad;
    }
}
