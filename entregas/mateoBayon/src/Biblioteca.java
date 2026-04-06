class Usuario {
    private String nombre;
    private String DNI;
    private String direccion;

    public Usuario(String nombre, String DNI, String direccion) {}
}

class Libro {
    private String titulo;
    private String autor;
    private int codigoUnico;

    public Libro(String titulo, String autor, int codigoUnico) {}
}

class Prestamo {
    private String fPrestamo;
    private String fDevolucion;
    private String fLimite;

    public Prestamo(String fPrestamo, String fDevolucion, String fLimite) {}
    public int calcularRetraso () { return 0; }
}

class Biblioteca {
    private String nombre;
    private Libro[] libros;
    private Usuario[] usuarios;
    private Prestamo[] prestamos;

    public void crearBiblioteca(String nombre) {}
    public boolean registrarPrestamos(String fPrestamo, String fLimite) { return false; }
    public Prestamo[] consultarPrestamos(String Nombre, String Titulo, String fPrestamo, String fDevolucion) { return null; }   
}