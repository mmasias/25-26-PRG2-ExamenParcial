public class Pedido {

    private Cliente cliente;
    private Producto[] productos;
    private int numeroProductos;
    private String estado;

    public Pedido(Cliente cliente) {
        this.cliente = cliente;
        productos = new Producto[100];
        numeroProductos = 0;
        estado = "PENDIENTE";
    }

    public void agregarProducto(Producto producto) {
        productos[numeroProductos] = producto;
        numeroProductos++;
    }

    public double calcularTotal() {

        double total = 0;

        for (int i = 0; i < numeroProductos; i++) {
            total = total + productos[i].getPrecio();
        }

        return total;
    }

    public void cambiarEstado(String estado) {
        this.estado = estado;
    }

    public String getEstado() {
        return estado;
    }

    public Cliente getCliente() {
        return cliente;
    }
}
