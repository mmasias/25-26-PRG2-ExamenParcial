class Biblioteca {

    private String nombre;
    private Libro[] libros;
    private Usuario[] usuarios;
    private Prestamo[] prestamos;

public Biblioteca(String nombre) {
    this.nombre = nombre;
    this.libros = new Libro[0];
    this.usuarios = new Usuario[0];
    this.prestamos = new Prestamo[0];
}

public void agregarLibro(Libro l) {
    libros.add(l);
}

public void registrarUsuario(Usuario u) {
    usuarios.add(u);
}

public Prestamo prestarLibro (String codigoLibro, String dniUsuario, String fecha) {
    Libro l = buscarLibro(codigoLibro);
    Usuario u = buscarUsuario(dniUsuario);
    if(l==null || u==null || l.estaPrestado()) return null;

    Prestamo p = new Prestamo(l, u, fecha);
    prestamos.add(p);
    u.registrarPrestamo(p);
    l.marcarPrestado();
    return p;
    }


public Prestamo devolverLibro(String codigoLibro, String dniUsuario, String fecha){
    for(Prestamo p : prestamos) {
        if(p.getLibro().getCodigo().equals(codigoLibro) && p.diasRetraso fecha>=0) {
        p.registrarDevolucion(fecha);
        return;
        }
    }
}

public Usuario[] usuariosConPrestamosVencidos(String hoy){
    Usuario[] lista=new Usuario[0];
    for(Prestamo p : prestamos) {
        if(p.estavencido(hoy)){
            if(!lista.contains(p.getUsuario())) {
                lista.add(p.getUsuario());
            }
        }
    }
    return lista;
}

public Prestamo[] historialUsuario(String dni){
    Usuario u = buscarUsuario(dni);
    return u != null ? u.getHistorial() : new Prestamo[0];
}

private Libro buscarLibro(String codigo) {
    for(Libro l : libros) {
        if(l.getCodigo().equals(codigo)) return l;
    }
    return null;
}

private Usuario buscarUsuario(String dni) {
    for(Usuario u : usuarios) {
        if(u.getDni().equals(dni)) return u;
    }
    return null;
}
}