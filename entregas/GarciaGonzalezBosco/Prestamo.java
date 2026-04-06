class Prestamo {
    
    private Libro libro;
    private Usuario usuario;
    private String fechaPrestamo;
    private Sting fechaDevolucion;

    public Prestamo(Libro libro, Usuario usuario, String fechaPrestamo){
        this.libro = libro;
        this.usuario = usuario;
        this.fechaPrestamo = fechaPrestmo;
        this.fechaDevolucion = null;
}

    public void registrarDevolucion(String fecha){
        this.fechaDevolucion = fecha;
        libro.marcarDevuelto();
}

    public boolean estaVencido(String hoy){
        if(fechaDevolucion != null) return false;
        return hoy.compareTo(fechaPrestamo) > 14; 
}              

    public long disRetraso(String hoy){
        if(fechaDevolucion != null) return 0;
        long dias = (hoy.compareTo(fechaPrestamo));
        return diasPrestamo -14;
}

public Libro getLibro(){
    return libro;
}
    
public Usuario getUsuario(){
    return usuario;
}

public String toString(){
    return libro.getTitulo + " prestado a " + usuario.getNombre() + "("+ fechaPrestamo +(fechaDevolucion != null ? " devuelto " + fechaDevolucion : " sin devolver ") + ")";
}
}