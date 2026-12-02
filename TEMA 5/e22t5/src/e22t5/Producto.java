package e22t5;

public class Producto {

    private String nombre;
    private int precio;
    private int stock;

    public Producto() {
        this.nombre = "";
        this.precio = 0;
        this.stock = 0;
    }

    public Producto(String nombre, int precio, int stock) {
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getPrecio() {
        return precio;
    }

    public void setPrecio(int precio) {
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public boolean comprobarStock(int unidades) {
        return unidades <= stock;
    }

    public void actualizarStock(int unidades) {
        stock = stock - unidades;
    }

    @Override
    public String toString() {
        return "Nombre: " + nombre + ", Precio: " + precio + " euros, Stock: " + stock;
    }
}
