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
    }

    public void rechazar() {
    }

    public boolean estaConfirmado() {
        return false;
    }

    public boolean estaRechazado() {
        return false;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getNombre() {
        return nombre;
    }
}