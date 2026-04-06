class Libro{

    private String titulo;
    private String autor;
    private String codigo;
    private boolean prestado;

    public Libro(String titulo, String autor, String codigo) {
        this.titulo = titulo;
        this.autor = autor;
        this.codigo = codigo;
        this.prestado = false;
    }

    public String getTitulo() {
        return titulo;
    }
    
    public String getAutor() {
        return autor;
    }

    public String getCodigo() {
        return codigo;
    }

    public boolean  estaPrestado() {
        return prestado;
    }

    public void marcarPrestado() {
        prestado = true;
    }

    public void marcarDevuelto() {
        prestado = false;
    }

    public String toString(){
        return titulo + "(" + autor + ")[" + codigo + "]";
    }
}