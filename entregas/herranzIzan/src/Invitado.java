public class Invitado {

    private enum Estado {
        PENDIENTE, CONFIRMADO, RECHAZADO
    }

    private String nombre;
    private String telefono;
    private Estado estado;

    public Invitado(String nombre, String telefono) {
        this.nombre = nombre;
        this.telefono = telefono;
        this.estado = Estado.PENDIENTE;
    }

    public void confirmar() {
        estado = Estado.CONFIRMADO;
    }

    public void rechazar() {
        estado = Estado.RECHAZADO;
    }

    public boolean estaConfirmado() {
        return estado == Estado.CONFIRMADO;
    }

    public boolean estaRechazado() {
        return estado == Estado.RECHAZADO;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getNombre() {
        return nombre;
    }
}