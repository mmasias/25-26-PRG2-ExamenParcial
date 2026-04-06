public class Gimnasio {public class Gimnasio {
    private String nombre;
    private Socio[] socios;
    private int numeroSocios;
    private Reserva[] reservas;
    private int numeroReservas;

    public Gimnasio(String nombre) {
        this.nombre = nombre;
        this.socios = new Socio[100];
        this.numeroSocios = 0;
        this.reservas = new Reserva[100];
        this.numeroReservas = 0;
    }

    public void inscribirSocio(Socio socio) {
        assert socio != null;
        if (numeroSocios < socios.length) {
            socios[numeroSocios] = socio;
            numeroSocios++;
        }
    }

    public void agregarActividad(Actividad actividad) {
    }

    public void hacerReserva(Socio socio, Actividad actividad, Fecha fecha) {
    }

    public void cancelarReserva(Socio socio, Actividad actividad, Fecha fecha) {
    }

    public void realizarReserva(Socio socio, Actividad actividad, Fecha fecha) {
    }

    public void consultarOcupacion(Actividad actividad) {
    }

    public void mostrar() {
    }
}
