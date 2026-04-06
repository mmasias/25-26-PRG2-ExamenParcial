import java.util.ArrayList;

public class Fiesta {

    private String nombre;
    private String fecha;
    private String lugar;
    private int aforo;

    private ArrayList<Invitado> invitados;
    private ArrayList<ItemMenu> menu;

    public Fiesta(String nombre, String fecha, String lugar, int aforo) {
        this.nombre = nombre;
        this.fecha = fecha;
        this.lugar = lugar;
        this.aforo = aforo;
        this.invitados = new ArrayList<>();
        this.menu = new ArrayList<>();
    }

    public void agregarInvitado(Invitado invitado) {
        if (invitado != null && buscarInvitadoPorTelefono(invitado.getTelefono()) == null) {
            invitados.add(invitado);
        }
    }

    public void enviarInvitaciones() {
        for (Invitado invitado : invitados) {
            System.out.println("Invitación enviada a " + invitado.getNombre() +
                    " - Tel: " + invitado.getTelefono());
        }
    }

    public void confirmarAsistencia(String telefono) {
    }

    public void rechazarAsistencia(String telefono) {
    }

    public void agregarItemMenu(ItemMenu itemMenu) {
    }

    public int getNumeroConfirmados() {
        int contador = 0;

        for (Invitado invitado : invitados) {
            if (invitado.estaConfirmado()) {
                contador++;
            }
        }

        return contador;
    }

    public double getCostosTotalMenu() {
        return 0.0;
    }

    private Invitado buscarInvitadoPorTelefono(String telefono) {
        for (Invitado invitado : invitados) {
            if (invitado.getTelefono().equals(telefono)) {
                return invitado;
            }
        }
        return null;
    }
}