public class Invitado {

    private enum Estado {
        PENDIENTE, CONFIRMADO, RECHAZADO
    }

    private String nombre;
    private String telefono;
    private Estado estado;

    public Invitado(String nombre, String telefono) {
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
        return "";
    }

    public String getNombre() {
        return "";
    }
}