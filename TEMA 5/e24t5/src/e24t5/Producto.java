package e24t5;

public class Producto {

    private String fechaCaducidad;
    private int numeroLote;

    public Producto() {
        this.fechaCaducidad = "";
        this.numeroLote = 0;
    }

    public Producto(String fechaCaducidad, int numeroLote) {
        this.fechaCaducidad = fechaCaducidad;
        this.numeroLote = numeroLote;
    }

    public String getFechaCaducidad() {
        return fechaCaducidad;
    }

    public void setFechaCaducidad(String fechaCaducidad) {
        this.fechaCaducidad = fechaCaducidad;
    }

    public int getNumeroLote() {
        return numeroLote;
    }

    public void setNumeroLote(int numeroLote) {
        this.numeroLote = numeroLote;
    }

    public void mostrarInformacion() {
        System.out.println("Fecha de caducidad: " + fechaCaducidad);
        System.out.println("Número de lote: " + numeroLote);
    }

    @Override
    public String toString() {
        return "Fecha de caducidad: " + fechaCaducidad + ", Número de lote: " + numeroLote;
    }
}
