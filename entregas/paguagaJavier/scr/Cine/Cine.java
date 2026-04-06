package entregas.paguagaJavier.scr.Cine;

import java.util.ArrayList;
import java.util.List;

public class Cine {
    private String nombre;
    private List<Pelicula> peliculas;
    private List<Sala> salas;
    private List<Proyeccion> proyecciones;

    public Cine(String nombre) {
        this.nombre = nombre;
        this.peliculas = new ArrayList<>();
        this.salas = new ArrayList<>();
        this.proyecciones = new ArrayList<>();
    }

    public void agregarPelicula(Pelicula pelicula) { peliculas.add(pelicula); }
    public void agregarSala(Sala sala) { salas.add(sala); }
    public void agregarProyeccion(Proyeccion proyeccion) { proyecciones.add(proyeccion); }

    public boolean esApta(Pelicula pelicula, int edadCliente) {
        String clasificacion = pelicula.Clasificacion();
        
        if (clasificacion.equals("G")) return true;
        if (clasificacion.equals("PG-13") && edadCliente >= 13) return true;
        if (clasificacion.equals("R") && edadCliente >= 18) return true; else return false;
    }

    public boolean estaSalaDisponible(Sala sala, String horario) {
        for (Proyeccion p : proyecciones) {
            if (p.Sala().Id() == sala.Id() && p.fechaHora().equals(horario)) {
                return false;
            }
        }
        return true;
    }

    public double calcularRecaudacionPelicula(String tituloPelicula) {
        double total = 0;
        for (Proyeccion proyyeccion : proyecciones) {
            if (proyyeccion.Pelicula().Titulo().equalsIgnoreCase(tituloPelicula)) {
                total += proyyeccion.PrecioEntrada() * proyyeccion.EntradasVendidas();
            }
        }
        return total;
    }
}
