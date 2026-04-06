package entregas.paguagaJavier.scr.Cine;

public class Cliente {
    
    public static void main(String[] args) {
        Cine cinePrincipal = new Cine("Cine Multiplex");

        Pelicula peliculaDune = new Pelicula("Dune 2", "Denis Villeneuve", 166, "PG-13");
        Sala salaCinco = new Sala(5, 150);
        
        cinePrincipal.agregarPelicula(peliculaDune);
        cinePrincipal.agregarSala(salaCinco);

        Proyeccion proyeccionDune = new Proyeccion(peliculaDune, salaCinco, "21:00", 12.0, 100);
        cinePrincipal.agregarProyeccion(proyeccionDune);

        System.out.println("Resultados del Cine:");

        boolean esAptaParaCliente = cinePrincipal.esApta(peliculaDune, 15);
        System.out.println("Apta para 15 años: " + esAptaParaCliente);

        boolean salaDisponible = cinePrincipal.estaSalaDisponible(salaCinco, "21:00");
        System.out.println("Sala disponible a las 21:00: " + salaDisponible);

        double recaudacionTotal = cinePrincipal.calcularRecaudacionPelicula("Dune 2");
        System.out.println("Recaudacion de Dune 2: " + recaudacionTotal);
    }
}