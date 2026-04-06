class Usuario {

    private String dni;
    private String nombre;
    private String direccion;
    private Prestamo[] historial;

    public Usuario(String dni, String nombre, String direccion){
        this.dni = dni;
        this.nombre = nombre;
        this.direccion = direccion;
        this.historial = new Prestamo[0];
    } 

    public String getDni(){
    return dni;
    }
    public String getNombre(){
    return nombre;
    }

    public void registrarPrestamo(Prestamo p){
        historial.add(p);
    }

    public Prestamo[] getHistorial(){
        return historial;
    }

    public String toString(){
        return nombre + " (" + dni + ")";
    }

}