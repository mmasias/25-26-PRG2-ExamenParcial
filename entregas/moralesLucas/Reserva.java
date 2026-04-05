class Reserva {
    private Socio socio;
    private Actividad actividad;
    private String fecha;

    public Reserva(Socio socio, Actividad actividad, String fecha) {
        this.socio = socio;
        this.actividad = actividad;
        this.fecha = fecha;
    }

    public Socio socio() { return socio; }
    public Actividad actividad() { return actividad; }
    public String fecha() { return fecha; }
}