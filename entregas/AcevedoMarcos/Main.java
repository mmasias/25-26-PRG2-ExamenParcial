import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;
class Producto {
    private String codigo;
    private String nombre;
    private double precio;
    private int stock;    

    public Producto(String codigo, String nombre, double precio, int stock) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }
        public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public int getStock() {
        return stock;
    }

    public void actualizarStock(int cantidad) {
        stock += cantidad;
    }
}
class Cliente {

    private String nombre;
    private String email;
    private String direccion;

    public Cliente(String nombre, String email, String direccion) {
        this.nombre = nombre;
        this.email = email;
        this.direccion = direccion;
    }
    public String getNombre() {
        return nombre;
    }

    public String getEmail() {
        return email;
    }

    public String getDireccion() {
        return direccion;
    }
}
enum EstadoPedido {
    ENVIADO,
    PENDIENTE,
    ENTREGADO
}
class Pedido {

    private Cliente cliente;
    private List<Producto> productos;
    private LocalDate fecha;
    private EstadoPedido estado;

    public Pedido(Cliente cliente) {
        this.cliente = cliente;
        this.productos = new ArrayList<>();
        this.fecha = LocalDate.now();
        this.estado = EstadoPedido.PENDIENTE;
    }

public void agregarProducto(Producto producto) {
        productos.add(producto);
    }

    public double calcularTotal() {

        double total = 0;

        for (Producto p : productos) {
            total += p.getPrecio();
        }

        return total;
    }

public Cliente getCliente() {
        return cliente;
    }

    public List<Producto> getProductos() {
        return productos;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public EstadoPedido getEstado() {
        return estado;
    }

    public void cambiarEstado(EstadoPedido estado) {
        this.estado = estado;
    }
}
class Tienda {

    private String nombre;
    private List<Producto> productos;
    private List<Cliente> clientes;
    private List<Pedido> pedidos;

    public Tienda(String nombre) {
        this.nombre = nombre;
        productos = new ArrayList<>();
        clientes = new ArrayList<>();
        pedidos = new ArrayList<>();
    }
    public void agregarProducto(Producto producto) {
        productos.add(producto);
    }

    public void agregarCliente(Cliente cliente) {
        clientes.add(cliente);
    }
    public Pedido crearPedido(Cliente cliente) {

        Pedido pedido = new Pedido(cliente);
        pedidos.add(pedido);

        return pedido;
    }

    public void agregarProductoPedido(Pedido pedido, Producto producto) {

        if (producto.getStock() > 0) {
            pedido.agregarProducto(producto);
            producto.actualizarStock(-1);
        }
    }
}
public class Main {

    public static void main(String[] args) {
                Tienda tienda = new Tienda("TechStore Online");

        Producto P1 = new Producto("L001", "Laptop HP", 800, 10);
        Producto P2 = new Producto("M001", "Monitor Samsung", 200, 15);
        Producto P3 = new Producto("T001", "Teclado Logitech", 50, 20);

        tienda.agregarProducto(P1);
        tienda.agregarProducto(P2);
        tienda.agregarProducto(P3);

        Cliente C1 = new Cliente("Carlos Ruiz", "carlos@email.com", "Madrid");
        Cliente C2 = new Cliente("Ana Martínez", "ana@email.com", "Barcelona");

        tienda.agregarCliente(C1);
        tienda.agregarCliente(C2);

        Pedido Pedido1 = tienda.crearPedido(C1);

        tienda.agregarProductoPedido(Pedido1, P1);
        tienda.agregarProductoPedido(Pedido1, P2);

        Pedido1.cambiarEstado(EstadoPedido.ENVIADO);

        Pedido Pedido2 = tienda.crearPedido(C2);

        tienda.agregarProductoPedido(Pedido2, P3);

    }
}

