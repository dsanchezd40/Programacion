package e24t5;

public class ProductoCongelado extends Producto {

    private int temperaturaCongelacion;

    public ProductoCongelado() {
        super();
        this.temperaturaCongelacion = 0;
    }

    public ProductoCongelado(String fechaCaducidad, int numeroLote, int temperaturaCongelacion) {
        super(fechaCaducidad, numeroLote);
        this.temperaturaCongelacion = temperaturaCongelacion;
    }

    public int getTemperaturaCongelacion() {
        return temperaturaCongelacion;
    }

    public void setTemperaturaCongelacion(int temperaturaCongelacion) {
        this.temperaturaCongelacion = temperaturaCongelacion;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("--- PRODUCTO CONGELADO ---");
        super.mostrarInformacion();
        System.out.println("Temperatura de congelación recomendada: " + temperaturaCongelacion + " ºC");
    }

    @Override
    public String toString() {
        return super.toString() + ", Temperatura de congelación: " + temperaturaCongelacion + " ºC";
    }
}
