import java.util.*;

public class restaurante {
    private String nombre;
    private List<reserva> reservas;
    private List<menu> menus;
    private List<mesas> mesasList;

    public restaurante(String nombre, List<reserva> reservas, List<menu> menus, List<mesas> mesasList) {
        this.nombre = nombre;
        this.reservas = reservas;
        this.menus = menus;
        this.mesasList = mesasList;
    }

    public void mostrar() {
        System.out.println("restaurante: " + nombre);
        System.out.println();
        System.out.println("mesas:");
        for (mesas m : mesasList) {
            System.out.println("mesa " + m.getNumeroMesa() + " - capacidad: " + m.getCapacidad() + " personas");
        }
        System.out.println();
        System.out.println("Menu:");
        for (menu m : menus) {
            System.out.println(m.getTipoDePlato() + ": \"" + m.getNombrePlato() + "\" - " + m.getPrecio() + "\u20AC");
        }
        System.out.println();
        System.out.println("Reservas:");
        for (reserva r : reservas) {
            System.out.println("\"" + r.getNombre() + "\" - Mesa " + r.getNumeroMesa() + " - " + r.getFecha() + " - " + r.getCapacidad() + " personas");
        }
    }

    public void hacerReserva(reserva r) {
        reservas.add(r);
    }

    public void consultarDisponibilidad() {
        System.out.println("Disponibilidad de mesas:");
        for (mesas m : mesasList) {
            boolean ocupada = false;
            for (reserva r : reservas) {
                if (r.getNumeroMesa() == m.getNumeroMesa()) {
                    ocupada = true;
                    break;
                }
            }
            String estado = ocupada ? "Ocupada" : "Libre";
            System.out.println("Mesa " + m.getNumeroMesa() + " - " + estado);
        }
    }

    public double calcularCosto(List<menu> platos) {
        double total = 0;
        for (menu m : platos) {
            total += m.getPrecio();
        }
        return total;
    }
}
