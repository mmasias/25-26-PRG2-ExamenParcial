package entregas.paguagaJavier.scr.Cine;

public class Proyeccion {
    
    private Pelicula pelicula;
    private Sala sala;
    private String horario;
    private double precio;
    private int ventas;

    public Proyeccion(Pelicula pelicula, Sala sala, String horario, double precio, int ventas) {
        this.pelicula = pelicula;
        this.sala = sala;
        this.horario = horario;
        this.precio = precio;
        this.ventas = ventas;
    }

    public Proyeccion() {
    }
    public Proyeccion(Proyeccion proyeccion) {
        this.pelicula = proyeccion.pelicula.clone();
        this.sala = proyeccion.sala;
        this.horario = proyeccion.horario;
        this.precio = proyeccion.precio;
        this.ventas = proyeccion.ventas;
    }

    public Proyeccion clone() {
        return new Proyeccion(this);
    }

    public void recaudar() {
        double recaudacion = precio * ventas;
        System.out.println("Recaudación total: " + recaudacion);
    }
}
