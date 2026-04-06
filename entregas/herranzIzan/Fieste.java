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
        Invitado invitado = buscarInvitadoPorTelefono(telefono);

        if (invitado == null) {
            return;
        }

        if (invitado.estaConfirmado()) {
            return;
        }

        if (getNumeroConfirmados() < aforo) {
            invitado.confirmar();
        } else {
            invitado.rechazar();
        }
    }

    public void rechazarAsistencia(String telefono) {
        Invitado invitado = buscarInvitadoPorTelefono(telefono);

        if (invitado != null) {
            invitado.rechazar();
        }
    }

    public void agregarItemMenu(ItemMenu itemMenu) {
        if (itemMenu != null) {
            menu.add(itemMenu);
        }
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
        double total = 0.0;

        for (ItemMenu item : menu) {
            total += item.getCosto();
        }

        return total;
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