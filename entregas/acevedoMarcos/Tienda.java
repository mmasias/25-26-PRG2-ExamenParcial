public class Tienda {

    private String nombre;
    private Producto[] productos;
    private Cliente[] clientes;
    private Pedido[] pedidos;

    private int numProductos;
    private int numClientes;
    private int numPedidos;

    public Tienda(String nombre) {

        this.nombre = nombre;

        productos = new Producto[100];
        clientes = new Cliente[100];
        pedidos = new Pedido[100];

        numProductos = 0;
        numClientes = 0;
        numPedidos = 0;
    }

    public void agregarProducto(Producto producto) {

        productos[numProductos] = producto;
        numProductos++;
    }

    public void registrarCliente(Cliente cliente) {

        clientes[numClientes] = cliente;
        numClientes++;
    }

    public Pedido crearPedido(Cliente cliente) {

        Pedido pedido = new Pedido(cliente);

        pedidos[numPedidos] = pedido;
        numPedidos++;

        return pedido;
    }

    public void agregarProductoAPedido(Pedido pedido, Producto producto) {

        if (producto.getStock() > 0) {
            pedido.agregarProducto(producto);
            producto.actualizarStock(-1);
        }
    }
}
