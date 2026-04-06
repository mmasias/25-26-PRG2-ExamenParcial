public class menu {
    private String tipoDePlato;
    private String nombrePlato;
    private int precio;

    public menu(String tipoDePlato, String nombrePlato, int precio) {
        this.tipoDePlato = tipoDePlato;
        this.nombrePlato = nombrePlato;
        this.precio = precio;
    }

    public String getTipoDePlato() {
        return tipoDePlato;
    }

    public String getNombrePlato() {
        return nombrePlato;
    }

    public int getPrecio() {
        return precio;
    }
}
