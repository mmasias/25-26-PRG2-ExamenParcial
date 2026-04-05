public class Main {
    public static void main(String[] args) {
        
        Fiesta cumpleCarlos = new Fiesta("Cumpleaños de Carlos", "15/04/2025", "Salón Principal", 2);

        Invitado maria = new Invitado("María López", "600123456");
        Invitado pedro = new Invitado("Pedro Sánchez", "600789012");
        Invitado laura = new Invitado("Laura García", "600345678");

        cumpleCarlos.agregarInvitado(maria);
        cumpleCarlos.agregarInvitado(pedro);
        cumpleCarlos.agregarInvitado(laura);

        cumpleCarlos.confirmarAsistencia(maria);
        cumpleCarlos.confirmarAsistencia(pedro);
        cumpleCarlos.confirmarAsistencia(laura);

        ArticuloMenu refresco = new ArticuloMenu(TipoArticulo.BEBIDA, "Refresco cola", 20, 1.50);
        ArticuloMenu pizza = new ArticuloMenu(TipoArticulo.COMIDA, "Pizza", 15, 8.00);
        ArticuloMenu agua = new ArticuloMenu(TipoArticulo.BEBIDA, "Agua mineral", 30, 0.80);

        cumpleCarlos.agregarArticuloMenu(refresco);
        cumpleCarlos.agregarArticuloMenu(pizza);
        cumpleCarlos.agregarArticuloMenu(agua);

        int confirmados = cumpleCarlos.consultarNumeroConfirmados();
        double costeMenu = cumpleCarlos.calcularCosteTotalMenu();
        
        System.out.println("Invitados confirmados: " + confirmados);
        System.out.println("Coste total del menú: " + costeMenu + "€");
    }
}