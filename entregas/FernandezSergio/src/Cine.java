class Pelicula {
    private String titulo;
    private String director;
    private int duracion;
    private String clasificacion;

    public Pelicula(String titulo, String director, int duracion, String clasificacion) {
        this.titulo = titulo;
        this.director = director;
        this.duracion = duracion;
        this.clasificacion = clasificacion;
    }
    public String getTitulo() { return titulo; }
}

class Sala {
    private int numero;
    private int capacidad;

    public Sala(int numero, int capacidad) {
        this.numero = numero;
        this.capacidad = capacidad;
    }
    public int getNumero() { return numero; }
    public int getCapacidad() { return capacidad; }
}

class Proyeccion {
    private Pelicula pelicula;
    private Sala sala;
    private String fechaHora;
    private double precio;
    private int entradasVendidas;

    public Proyeccion(Pelicula pelicula, Sala sala, String fechaHora, double precio) {
        this.pelicula = pelicula;
        this.sala = sala;
        this.fechaHora = fechaHora;
        this.precio = precio;
        this.entradasVendidas = 0;
    }

    public void registrarVenta(int cantidad) {

        if (cantidad <= consultarDisponibilidad()) {
            this.entradasVendidas += cantidad;
        }
    }

    public int consultarDisponibilidad() {
        return sala.getCapacidad() - entradasVendidas;
    }

    public double calcularRecaudacion() {
        return entradasVendidas * precio;
    }

    public Pelicula getPelicula() { return pelicula; }
    public Sala getSala() { return sala; }
}