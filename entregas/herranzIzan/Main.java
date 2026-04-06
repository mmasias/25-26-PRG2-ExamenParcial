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
    }

    private static void mostrarEstado(Invitado invitado) {
    }
}