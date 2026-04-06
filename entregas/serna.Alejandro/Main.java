import java.util.*;

public class Main {
    public static void main(String[] args) {
        String nombreRestaurante = "La cocina de mama";

        List<mesas> mesasList = new ArrayList<>();
        mesasList.add(new mesas(1, 2));
        mesasList.add(new mesas(2, 4));
        mesasList.add(new mesas(3, 5));
        mesasList.add(new mesas(4, 2));

        List<menu> menusList = new ArrayList<>();
        menusList.add(new menu("entrante", "Ensalada cesar", 12));
        menusList.add(new menu("principal", "Filete de ternera", 25));
        menusList.add(new menu("principal", "Paella", 22));
        menusList.add(new menu("postre", "Flan de huevo", 6));

        List<reserva> reservasList = new ArrayList<>();
        reservasList.add(new reserva("Pedro Garcia", 2, "01/04/2026", 4));
        reservasList.add(new reserva("Maria Lopez", 1, "02/04/2026", 2));

        restaurante rest = new restaurante(nombreRestaurante, reservasList, menusList, mesasList);

        rest.mostrar();

        cliente cliente = new cliente();
        Scanner scanner = cliente.scanner;

        while (true) {
            System.out.println("\nOpciones:");
            System.out.println("1. Mostrar información del restaurante");
            System.out.println("2. Hacer una reserva");
            System.out.println("3. Consultar disponibilidad de mesas");
            System.out.println("4. Calcular costo de una reserva");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");
            int opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    rest.mostrar();
                    break;
                case 2:
                    System.out.print("Nombre: ");
                    String nombre = scanner.nextLine();
                    System.out.print("Número de mesa: ");
                    int numMesa = scanner.nextInt();
                    System.out.print("Capacidad: ");
                    int cap = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Fecha: ");
                    String fecha = scanner.nextLine();
                    reserva nuevaReserva = new reserva(nombre, numMesa, fecha, cap);
                    rest.hacerReserva(nuevaReserva);
                    System.out.println("Reserva realizada.");
                    break;
                case 3:
                    rest.consultarDisponibilidad();
                    break;
                case 4:
                    List<menu> platosSeleccionados = new ArrayList<>();
                    System.out.println("Menú disponible:");
                    for (int i = 0; i < menusList.size(); i++) {
                        System.out.println((i + 1) + ". " + menusList.get(i).getTipoDePlato() + ": " + menusList.get(i).getNombrePlato() + " - " + menusList.get(i).getPrecio() + "€");
                    }
                    System.out.print("Ingrese los números de los platos separados por comas: ");
                    String[] indices = scanner.nextLine().split(",");
                    for (String idx : indices) {
                        int index = Integer.parseInt(idx.trim()) - 1;
                        if (index >= 0 && index < menusList.size()) {
                            platosSeleccionados.add(menusList.get(index));
                        }
                    }
                    double costo = rest.calcularCosto(platosSeleccionados);
                    System.out.println("Costo total: " + costo + "€");
                    break;
                case 5:
                    System.out.println("Saliendo...");
                    scanner.close();
                    return;
                default:
                    System.out.println("Opción inválida.");
            }
        }
    }
}