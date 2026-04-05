class Actividad {

    private String nombre;
    private String monitor;
    private String horario;
    private int aforoMaximo;

    public Actividad(String nombre, String monitor, String horario, int aforoMaximo) {
        this.nombre = nombre;
        this.monitor = monitor;
        this.horario = horario;
        this.aforoMaximo = aforoMaximo;
    }

    public String nombre() {
        return this.nombre;
    }

    public String monitor() {
        return this.monitor;
    }

    public String horario() {
        return this.horario;
    }

    public int aforoMaximo() {
        return this.aforoMaximo;
    }
}