public class Main {

    public static void main(String[] args) {

        Tienda tienda = new Tienda("TechStore");

        Producto p1 = new Producto("L001", "Laptop", 800, 10);
        Producto p2 = new Producto("M001", "Monitor", 200, 15);
        Producto p3 = new Producto("T001", "Teclado", 50, 20);

        tienda.agregarProducto(p1);
        tienda.agregarProducto(p2);
        tienda.agregarProducto(p3);

        Cliente c1 = new Cliente("Carlos", "carlos@email.com", "Madrid");
        Cliente c2 = new Cliente("Ana", "ana@email.com", "Barcelona");

        tienda.registrarCliente(c1);
        tienda.registrarCliente(c2);

        Pedido pedido1 = tienda.crearPedido(c1);

        tienda.agregarProductoAPedido(pedido1, p1);
        tienda.agregarProductoAPedido(pedido1, p2);

        pedido1.cambiarEstado("ENVIADO");

        System.out.println("Total pedido: " + pedido1.calcularTotal());
        System.out.println("Estado pedido: " + pedido1.getEstado());
    }
}
