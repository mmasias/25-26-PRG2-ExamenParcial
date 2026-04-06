package entregas.paguagaJavier.scr.Cine;

public class Pelicula {

    private String titulo;
    private String director;
    private int duracion;
    private String clasificaciónEdad;

    public Pelicula(String titulo, String director, int duracion, String clasificaciónEdad) {
        this.titulo = titulo;
        this.director = director;
        this.duracion = duracion;
        this.clasificaciónEdad = clasificaciónEdad;
    }

        public Pelicula() {
    }

    public Pelicula(Pelicula pelicula) {
        this.titulo = pelicula.titulo;
        this.director = pelicula.director;
        this.duracion = pelicula.duracion;
        this.clasificaciónEdad = pelicula.clasificaciónEdad;
    }

    public Pelicula clone() {
        return new Pelicula(this);
    }

    public String Titulo() { return titulo; }
    public String Director() { return director; }
    public int Duracion() { return duracion; }
    public String Clasificacion() { return clasificaciónEdad; }
}
