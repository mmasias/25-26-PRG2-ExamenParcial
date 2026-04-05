import java.util.ArrayList;
import java.util.List;

enum TipoArticulo { BEBIDA, COMIDA }

class ArticuloMenu {
    private TipoArticulo tipo;
    private String nombre;
    private int cantidad;
    private double precioUnitario;

    public ArticuloMenu(TipoArticulo tipo, String nombre, int cantidad, double precioUnitario) {
        this.tipo = tipo;
        this.nombre = nombre;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
    }

    public double getCosteTotalArticulo() {
        return cantidad * precioUnitario;
    }
}

public class Fiesta {
    private String nombre;
    private String fecha;
    private String lugar;
    private int aforoMaximo;
    private List<Invitado> invitados;
    private List<ArticuloMenu> menu;

    public Fiesta(String nombre, String fecha, String lugar, int aforoMaximo) {
        this.nombre = nombre;
        this.fecha = fecha;
        this.lugar = lugar;
        this.aforoMaximo = aforoMaximo;
        this.invitados = new ArrayList<>();
        this.menu = new ArrayList<>();
    }

    public void agregarInvitado(Invitado invitado) {
        invitados.add(invitado);
    }

    public void confirmarAsistencia(Invitado invitado) {
        if (consultarNumeroConfirmados() < aforoMaximo) {
            invitado.setEstado(EstadoConfirmacion.CONFIRMADO);
        } else {
            invitado.setEstado(EstadoConfirmacion.RECHAZADO);
        }
    }

    public void agregarArticuloMenu(ArticuloMenu articulo) {
        menu.add(articulo);
    }

    public int consultarNumeroConfirmados() {
        int contador = 0;
        for (Invitado i : invitados) {
            if (i.getEstado() == EstadoConfirmacion.CONFIRMADO) {
                contador++;
            }
        }
        return contador;
    }

    public double calcularCosteTotalMenu() {
        double total = 0;
        for (ArticuloMenu articulo : menu) {
            total += articulo.getCosteTotalArticulo();
        }
        return total;
    }
}