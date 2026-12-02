package e24t5;

public class ProductoCongelado extends Producto {

    private double temperaturaCongelacion;

    public ProductoCongelado(String fechaCaducidad, int numeroLote, double temperaturaCongelacion) {
        super(fechaCaducidad, numeroLote);
        this.temperaturaCongelacion = temperaturaCongelacion;
    }

    public double getTemperaturaCongelacion() {
        return temperaturaCongelacion;
    }

    public void setTemperaturaCongelacion(double temperaturaCongelacion) {
        this.temperaturaCongelacion = temperaturaCongelacion;
    }

    public void mostrarInformacion() {
        System.out.println("--- PRODUCTO CONGELADO ---");
        super.mostrarInformacion();
        System.out.println("Temperatura de congelación recomendada: " + temperaturaCongelacion + " ºC");
    }
}
