class fiesta{
    public Fiesta(String Nombre, String Telefono, String Estado):
    public String Nombre();
    public String Telefono();
    public String Estado();
    public String EstaPendiente();
    public String Pendiente();
    public String Confirmado();
    public String Rechazado();
}

class Menu{
    public Menu(String Tipo, String Nombre, String Cantidad, String PrecioUnitario):
    public String Tipo();
    public String Nombre();
    public String Cantidad();
    public String PrecioUnitario();
    public boolean Tipo();
    public void Comida();
    public void Bebida();
}

import java.util.ArrayList;
import java.util.List;

public class GestionFiesta {
private String nombreEvento;
private int aforoMaximo;
private List<Invitado> invitados;
private List<ArticuloMenu> menu;

public GestionFiesta(String nombre, int aforo) {
this.nombreEvento = nombre;
this.aforoMaximo = aforo;
this.invitados = new ArrayList<>();
this.menu = new ArrayList<>();
}

public void agregarInvitado(Invitado i) {
// Lógica de confirmación basada en aforo
long confirmados = invitados.stream()
.filter(inv -> inv.estado().equals("confirmado"))
.count();

if (confirmados < aforoMaximo) {
i.confirmar(true);
} else {
i.confirmar(false);
}
invitados.add(i);
}

public void agregarAlMenu(ArticuloMenu item) {
menu.add(item);
}

public double calcularCosteTotal() {
double total = 0;
for (ArticuloMenu item : menu) {
total += item.subtotal();
}
return total;
}
}
