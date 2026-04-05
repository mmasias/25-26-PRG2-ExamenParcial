enum EstadoConfirmacion { PENDIENTE, CONFIRMADO, RECHAZADO }

public class Invitado {
    private String nombre;
    private String telefono;
    private EstadoConfirmacion estado;

    public Invitado(String nombre, String telefono) {
        this.nombre = nombre;
        this.telefono = telefono;
        this.estado = EstadoConfirmacion.PENDIENTE;
    }

    public String getNombre() { return nombre; }
    public EstadoConfirmacion getEstado() { return estado; }
    public void setEstado(EstadoConfirmacion estado) { this.estado = estado; }
}