package e22t5;

public class Producto {

    private String nombre;
    private double precio;
    private int stock;

    public Producto(String nombre, double precio, int stock) {
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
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

    // Devuelve true si hay stock suficiente para las unidades pedidas
    public boolean hayStock(int unidades) {
        return unidades <= stock;
    }

    public void restarStock(int unidades) {
        this.stock = this.stock - unidades;
    }
}
