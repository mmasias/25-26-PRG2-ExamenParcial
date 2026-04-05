class Socio {
    private String dni;
    private String nombre;
    private boolean activo;

    public Socio(String dni, String nombre, boolean activo) {
        this.dni = dni;
        this.nombre = nombre;
        this.activo = activo;
    }

    public String dni() { return dni; }
    public String nombre() { return nombre; }
    public boolean estaActivo() { return activo; }
}