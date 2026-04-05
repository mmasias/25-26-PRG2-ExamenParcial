class Gimnasio {

    private String nombre;
    private Socio[] socios;
    private Actividad[] actividades;
    private Reserva[] reservas;

    private int numSocios;
    private int numActividades;
    private int numReservas;

    public Gimnasio(String nombre, int maxSocios, int maxActividades, int maxReservas) {
        this.nombre = nombre;
        this.socios = new Socio[maxSocios];
        this.actividades = new Actividad[maxActividades];
        this.reservas = new Reserva[maxReservas];
        this.numSocios = 0;
        this.numActividades = 0;
        this.numReservas = 0;
    }

    public void agregarActividad(Actividad actividad) {
        this.actividades[this.numActividades] = actividad;
        this.numActividades++;
    }

    public void inscribirSocio(Socio socio) {
        this.socios[this.numSocios] = socio;
        this.numSocios++;
    }

    public void realizarReserva(String dni, String nombreActividad, String fecha) {

        Socio socio = this.buscarSocio(dni);
        Actividad actividad = this.buscarActividad(nombreActividad);

        if (socio != null && socio.estaActivo() && actividad != null) {

            if (this.ocupacionActividad(nombreActividad, fecha) < actividad.aforoMaximo()) {

                this.reservas[this.numReservas] = new Reserva(socio, actividad, fecha);
                this.numReservas++;
            }
        }
    }

    public void cancelarReserva(String dni, String nombreActividad, String fecha) {

        for (int i = 0; i < this.numReservas; i++) {

            if (this.reservas[i].socio().dni().equals(dni) &&
                this.reservas[i].actividad().nombre().equals(nombreActividad) &&
                this.reservas[i].fecha().equals(fecha)) {

                this.reservas[i] = this.reservas[this.numReservas - 1];
                this.numReservas--;
                i--;
            }
        }
    }

    public int ocupacionActividad(String nombreActividad, String fecha) {

        int contador = 0;

        for (int i = 0; i < this.numReservas; i++) {

            if (this.reservas[i].actividad().nombre().equals(nombreActividad) &&
                this.reservas[i].fecha().equals(fecha)) {

                contador++;
            }
        }

        return contador;
    }

    private Socio buscarSocio(String dni) {

        for (int i = 0; i < this.numSocios; i++) {

            if (this.socios[i].dni().equals(dni)) {
                return this.socios[i];
            }
        }

        return null;
    }

    private Actividad buscarActividad(String nombre) {

        for (int i = 0; i < this.numActividades; i++) {

            if (this.actividades[i].nombre().equals(nombre)) {
                return this.actividades[i];
            }
        }

        return null;
    }
}