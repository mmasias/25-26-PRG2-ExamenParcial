public class Main {

    public static void main(String[] args) {

        Fiesta fiesta = new Fiesta(
                "Cumpleaños de Carlos",
                "15/04/2025",
                "Salón Principal",
                2
        );

        Invitado maria = new Invitado("María López", "600123456");
        Invitado pedro = new Invitado("Pedro Sánchez", "600789012");
        Invitado laura = new Invitado("Laura García", "600345678");

        fiesta.agregarInvitado(maria);
        fiesta.agregarInvitado(pedro);
        fiesta.agregarInvitado(laura);

        fiesta.enviarInvitaciones();

        fiesta.confirmarAsistencia("600123456");
        fiesta.confirmarAsistencia("600789012");
        fiesta.confirmarAsistencia("600345678");

        fiesta.agregarItemMenu(new ItemMenu("Bebida", "Refresco cola", 20, 1.50));
        fiesta.agregarItemMenu(new ItemMenu("Comida", "Pizza", 15, 8.00));
        fiesta.agregarItemMenu(new ItemMenu("Bebida", "Agua mineral", 30, 0.80));

        System.out.println();
        System.out.println("Estado invitados:");
        mostrarEstado(maria);
        mostrarEstado(pedro);
        mostrarEstado(laura);

        System.out.println();
        System.out.println("Confirmados: " + fiesta.getNumeroConfirmados());
        System.out.println("Coste total del menú: " + fiesta.getCostosTotalMenu() + "€");
    }

    private static void mostrarEstado(Invitado invitado) {
        String estado = "Pendiente";

        if (invitado.estaConfirmado()) {
            estado = "Confirmado";
        } else if (invitado.estaRechazado()) {
            estado = "Rechazado";
        }

        System.out.println(invitado.getNombre() + " - Tel: " +
                invitado.getTelefono() + " - " + estado);
    }
}