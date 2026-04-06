public class ItemMenu {

    private String tipo;
    private String nombre;
    private int unidades;
    private double precioUnitario;

    public ItemMenu(String tipo, String nombre, int unidades, double precioUnitario) {
        this.tipo = tipo;
        this.nombre = nombre;
        this.unidades = unidades;
        this.precioUnitario = precioUnitario;
    }

    public double getCosto() {
        return 0.0;
    }

    public String getNombre() {
        return nombre;
    }
}