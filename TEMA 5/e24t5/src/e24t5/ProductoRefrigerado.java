package e24t5;

public class ProductoRefrigerado extends Producto {

    private String codigoSupervision;

    public ProductoRefrigerado() {
        super();
        this.codigoSupervision = "";
    }

    public ProductoRefrigerado(String fechaCaducidad, int numeroLote, String codigoSupervision) {
        super(fechaCaducidad, numeroLote);
        this.codigoSupervision = codigoSupervision;
    }

    public String getCodigoSupervision() {
        return codigoSupervision;
    }

    public void setCodigoSupervision(String codigoSupervision) {
        this.codigoSupervision = codigoSupervision;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("--- PRODUCTO REFRIGERADO ---");
        super.mostrarInformacion();
        System.out.println("Código del organismo de supervisión alimentaria: " + codigoSupervision);
    }

    @Override
    public String toString() {
        return super.toString() + ", Código de supervisión: " + codigoSupervision;
    }
}
