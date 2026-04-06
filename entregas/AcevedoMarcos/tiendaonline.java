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