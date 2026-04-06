
public class Producto {
 
    private String codigo;
    private String nombre;
    private double precio;
    private int stock;

    
    public Producto(String nombre, double precio, int stock, String codigo) {
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
        this.codigo = codigo;
    }

 
    public String getcodigo() {
        return this.codigo;
    }

    public String getnombre() {
        return this.nombre;
    }

    public double getprecio() {
        return this.precio;
    }

    public int getstock;  
    public void ActualizarStock(int stock) {
        this.stock = stock;
    }
}


public class Cliente {
    private String nombre;
    private String email;
    private String direccion;

    public Cliente(String nombre, String email, String direccion) {
        this.nombre = nombre;
        this.email = email;
        this.direccion = direccion;
    }

    public String get.nombre() {
        return this.nombre;
    }
}


public class Pedidos {
    private Cliente cliente;
    private Producto[] productos;
    private String fecha;
    private String estado;
    private double total;

    public Pedidos(Cliente cliente, Producto[] producto, String fecha, String estado) {
        this.cliente = cliente;
        this.productos = producto;
        this.fecha = fecha;
        this.estado = estado;
 
        double suma = 0;
        for (Producto p : producto) {
            suma += p.getprecio();  
        }
        this.total = suma;
    }

    public String getestado() {
        return this.estado;
    }

  
    public double getTotal() {
        return total;
    }

    public Cliente getCliente() {
        return cliente;
    }
}

public class TiendaOnline {

    private String nombre;
    private java.util.ArrayList<Producto> productos = new java.util.ArrayList<>();
    private java.util.ArrayList<Cliente> clientes = new java.util.ArrayList<>();
    private java.util.ArrayList<Pedidos> pedidos = new java.util.ArrayList<>();

    public Tienda(String nombre) {
        this.nombre = nombre;
    }

    public String get.nombre() {
        return this.nombre;
    }

    public static void main(String[] args) {
  
        TiendaOnline tienda = new TiendaOnline("TechStore Online");

    
        Producto laptop = new Producto("Laptop HP", 800, 10, "L001");
        Producto monitor = new Producto("Monitor Samsung", 200, 15, "M001");
        Producto teclado = new Producto("Teclado Logitech", 50, 20, "T001");

      
        class Auxiliar {
            void agregarProducto(TiendaOnline t, Producto p) {
                t.productos.add(p);
            }
            void registrarCliente(TiendaOnline t, Cliente c) {
                t.clientes.add(c);
            }
            void realizarPedido(TiendaOnline t, String nombreCliente, String[] codigos, String fecha, String estado) {
                Cliente cliente = null;
                for (Cliente c : t.clientes) {
                    if (c.get.nombre().equals(nombreCliente)) {
                        cliente = c;
                        break;
                    }
                }
                if (cliente == null) return;
                java.util.ArrayList<Producto> lista = new java.util.ArrayList<>();
                for (String cod : codigos) {
                    for (Producto p : t.productos) {
                        if (p.get.codigo().equals(cod) && p.get.stock > 0) {
                            lista.add(p);
                            p.ActualizarStock(p.get.stock - 1);
                            break;
                        }
                    }
                }
                Producto[] arr = lista.toArray(new Producto[0]);
                Pedidos ped = new Pedidos(cliente, arr, fecha, estado);
                t.pedidos.add(ped);
                System.out.println("Pedido realizado a " + nombreCliente + " por " + ped.getTotal() + "€");
            }
            void consultarEstado(TiendaOnline t, Cliente c, String fecha) {
                for (Pedidos p : t.pedidos) {
                    if (p.getCliente().get.nombre().equals(c.get.nombre()) && p.getFecha().equals(fecha)) {
                        System.out.println("Estado: " + p.get.estado());
                        return;
                    }
                }
            }
        }
        Auxiliar aux = new Auxiliar();

        aux.agregarProducto(tienda, laptop);
        aux.agregarProducto(tienda, monitor);
        aux.agregarProducto(tienda, teclado);

        Cliente carlos = new Cliente("Carlos Ruiz", "carlos@email.com", "Madrid");
        Cliente ana = new Cliente("Ana Martínez", "ana@email.com", "Barcelona");
        aux.registrarCliente(tienda, carlos);
        aux.registrarCliente(tienda, ana);

   
        String[] prodsCarlos = {"L001", "M001"};
        aux.realizarPedido(tienda, "Carlos Ruiz", prodsCarlos, "01/03/2025", "Enviado");
        String[] prodsAna = {"T001"};
        aux.realizarPedido(tienda, "Ana Martínez", prodsAna, "02/03/2025", "Pendiente");

        teclado.ActualizarStock(25);
        System.out.println("Stock actualizado de Teclado Logitech a 25");

     
        aux.consultarEstado(tienda, carlos, "01/03/2025");
        aux.consultarEstado(tienda, ana, "02/03/2025");
    }
}