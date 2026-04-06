class Usuario {
    private String nombre;
    private String DNI;
    private String direccion;

    public Usuario(String nombre, String DNI, String direccion) {
        this.nombre = nombre;
        this.DNI = DNI;
        this.direccion = direccion;
    }
}

class Libro {
    private String titulo;
    private String autor;
    private int codigoUnico;

    public Libro(String titulo, String autor, int codigoUnico) {
        this.titulo = titulo;
        this.autor = autor;
        this.codigoUnico = codigoUnico;
    }
}

class Prestamo {
    private String fPrestamo;
    private String fDevolucion;
    private String fLimite;

    public Prestamo(String fPrestamo, String fDevolucion, String fLimite) {
        this.fPrestamo = fPrestamo;
        this.fDevolucion = fDevolucion;
        this.fLimite = fLimite;
    }
    public int calcularRetraso () { return 0; }
}

class Biblioteca {
    private String nombre;
    private Libro[] libros;
    private Usuario[] usuarios;
    private Prestamo[] prestamos;
    private int contadorPrestamos = 0;

    public void crearBiblioteca(String nombre) {
        this.nombre = nombre;
        this.libros = new Libro[100];
        this.usuarios = new Usuario[100];
        this.prestamos = new Prestamo[100];
        contadorPrestamos = 0;
    }
    public boolean registrarPrestamos(String fPrestamo, String fLimite) { 
        if (this.contadorPrestamos < 100) {
            this.prestamos[contadorPrestamos] = new Prestamo(fPrestamo, null, fLimite);
            this.contadorPrestamos++;
            return true;
        } else {
            return false;
        }
    }
    public Prestamo[] consultarPrestamos(String Nombre, String Titulo, String fPrestamo, String fDevolucion) { 
        return null;
    }   
}