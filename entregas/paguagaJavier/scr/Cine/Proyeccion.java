package entregas.paguagaJavier.scr.Cine;

public class Proyeccion {
    
    private Pelicula pelicula;
    private Sala sala;
    private String fechaHora;
    private double precio;
    private int ventas;

    public Proyeccion(Pelicula pelicula, Sala sala, String fechaHora, double precio, int ventas) {
        this.pelicula = pelicula;
        this.sala = sala;
        this.fechaHora = fechaHora;
        this.precio = precio;
        this.ventas = ventas;
    }

    public Proyeccion() {
    }
    public Proyeccion(Proyeccion proyeccion) {
        this.pelicula = proyeccion.pelicula.clone();
        this.sala = proyeccion.sala.clone();
        this.fechaHora = proyeccion.fechaHora;
        this.precio = proyeccion.precio;
        this.ventas = proyeccion.ventas;
    }

    public Proyeccion clone() {
        return new Proyeccion(this);
    }

    public Pelicula Pelicula() { return pelicula; }
    public Sala Sala() { return sala; }
    public String fechaHora() { return fechaHora; }
    public double PrecioEntrada() { return precio; }
    public int EntradasVendidas() { return ventas; }

    public void recaudar() {
        double recaudacion = precio * ventas;
        System.out.println("Recaudación total: " + recaudacion);
    }
}
