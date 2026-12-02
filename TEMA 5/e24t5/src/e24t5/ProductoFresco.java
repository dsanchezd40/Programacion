package e24t5;

public class ProductoFresco extends Producto {

    private String fechaEnvasado;
    private String paisOrigen;

    public ProductoFresco() {
        super();
        this.fechaEnvasado = "";
        this.paisOrigen = "";
    }

    public ProductoFresco(String fechaCaducidad, int numeroLote, String fechaEnvasado, String paisOrigen) {
        super(fechaCaducidad, numeroLote);
        this.fechaEnvasado = fechaEnvasado;
        this.paisOrigen = paisOrigen;
    }

    public String getFechaEnvasado() {
        return fechaEnvasado;
    }

    public void setFechaEnvasado(String fechaEnvasado) {
        this.fechaEnvasado = fechaEnvasado;
    }

    public String getPaisOrigen() {
        return paisOrigen;
    }

    public void setPaisOrigen(String paisOrigen) {
        this.paisOrigen = paisOrigen;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("--- PRODUCTO FRESCO ---");
        super.mostrarInformacion();
        System.out.println("Fecha de envasado: " + fechaEnvasado);
        System.out.println("País de origen: " + paisOrigen);
    }

    @Override
    public String toString() {
        return super.toString() + ", Fecha de envasado: " + fechaEnvasado + ", País de origen: " + paisOrigen;
    }
}
