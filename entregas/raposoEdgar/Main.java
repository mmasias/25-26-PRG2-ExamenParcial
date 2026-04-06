import java.util.*;        

class Mesa {
    private int numero;
    private int capacidad;

    public Mesa(int numero, int capacidad) {
        this.numero = numero;
        this.capacidad = capacidad;
    }

    public int getNumero() {
        return numero;
    }

    public int getCapacidad() {
        return capacidad;
    }
}

class Plato {
    private String nombre;
    private String tipo;
    private double precio;

    public Plato(String nombre, String tipo, double precio) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.precio = precio;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public double getPrecio() {
        return precio;
    }
}
class Reserva {
    private String cliente;
    private Mesa mesa;
    private String fechaHora;
    private int numPersonas;
    private List<Plato> platos;

    public Reserva(String cliente, Mesa mesa, String fechaHora, int numPersonas, List<Plato> platos) {
        this.cliente = cliente;
        this.mesa = mesa;
        this.fechaHora = fechaHora;
        this.numPersonas = numPersonas;
        this.platos = platos;
    }

    public double calcularCoste() {
        double total = 0;
        for (Plato p : platos) {
            total += p.getPrecio();
        }
        return total;
    }

    public Mesa getMesa() {
        return mesa;
    }

    public String getFechaHora() {
        return fechaHora;
    }
}
class Restaurante {
    private String nombre;
    private List<Mesa> mesas;
    private List<Plato> menu;
    private List<Reserva> reservas;

    public Restaurante(String nombre) {
        this.nombre = nombre;
        mesas = new ArrayList<>();
        menu = new ArrayList<>();
        reservas = new ArrayList<>();
    }

    public void agregarMesa(Mesa mesa) {
        mesas.add(mesa);
    }

    public void agregarPlato(Plato plato) {
        menu.add(plato);
    }

    public void hacerReserva(Reserva reserva) {
        reservas.add(reserva);
    }

    public boolean mesaDisponible(Mesa mesa, String fechaHora) {
        for (Reserva r : reservas) {
            if (r.getMesa().getNumero() == mesa.getNumero() && 
                r.getFechaHora().equals(fechaHora)) {
                return false;
            }
        }
        return true;
    }
}

public class Main {
    public static void main(String[] args) {

        Restaurante r = new Restaurante("La Cocina de Mamá");

        Mesa m1 = new Mesa(1, 2);
        Mesa m2 = new Mesa(2, 4);
        Mesa m3 = new Mesa(3, 6);

        r.agregarMesa(m1);
        r.agregarMesa(m2);
        r.agregarMesa(m3);


        Plato p1 = new Plato("Ensalada César", "Entrante", 12);
        Plato p2 = new Plato("Filete de ternera", "Principal", 25);
        Plato p3 = new Plato("Paella", "Principal", 22);
        Plato p4 = new Plato("Flan de huevo", "Postre", 6);

        r.agregarPlato(p1);
        r.agregarPlato(p2);
        r.agregarPlato(p3);
        r.agregarPlato(p4);

        List<Plato> platos1 = new ArrayList<>();
        platos1.add(p2);
        platos1.add(p4);

        Reserva res1 = new Reserva("Pedro García", m2, "01/04/2025 20:00", 4, platos1);
        r.hacerReserva(res1);

        List<Plato> platos2 = new ArrayList<>();
        platos2.add(p1);
        platos2.add(p3);

        Reserva res2 = new Reserva("María López", m1, "02/04/2025 21:00", 2, platos2);
        r.hacerReserva(res2);

        System.out.println("Mesa 2 disponible: " + r.mesaDisponible(m2, "01/04/2025 20:00"));

        System.out.println("Coste reserva 1: " + res1.calcularCoste());
        System.out.println("Coste reserva 2: " + res2.calcularCoste());
    }
}