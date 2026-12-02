package e25t5;

public class Ordenador {

    private int memoriaRam;
    private int discoDuro;
    private String procesador;
    private String tarjetaGrafica;
    private double precio;

    public Ordenador() {
        this.memoriaRam = 0;
        this.discoDuro = 0;
        this.procesador = "";
        this.tarjetaGrafica = "";
        this.precio = 0;
    }

    public Ordenador(int memoriaRam, int discoDuro, String procesador, String tarjetaGrafica, double precio) {
        this.memoriaRam = memoriaRam;
        this.discoDuro = discoDuro;
        this.procesador = procesador;
        this.tarjetaGrafica = tarjetaGrafica;
        this.precio = precio;
    }

    // Getters (obtener...) y setters (establecer..., como pide el enunciado)
    public int obtenerMemoriaRam() {
        return memoriaRam;
    }

    public void establecerMemoriaRam(int memoriaRam) {
        this.memoriaRam = memoriaRam;
    }

    public int obtenerDiscoDuro() {
        return discoDuro;
    }

    public void establecerDiscoDuro(int discoDuro) {
        this.discoDuro = discoDuro;
    }

    public String obtenerProcesador() {
        return procesador;
    }

    public void establecerProcesador(String procesador) {
        this.procesador = procesador;
    }

    public String obtenerTarjetaGrafica() {
        return tarjetaGrafica;
    }

    public void establecerTarjetaGrafica(String tarjetaGrafica) {
        this.tarjetaGrafica = tarjetaGrafica;
    }

    public double obtenerPrecio() {
        return precio;
    }

    public void establecerPrecio(double precio) {
        this.precio = precio;
    }

    public void mostrarInformacion() {
        System.out.println("Memoria RAM: " + memoriaRam + " GB");
        System.out.println("Disco duro: " + discoDuro + " GB");
        System.out.println("Procesador: " + procesador);
        System.out.println("Tarjeta gráfica: " + tarjetaGrafica);
        System.out.println("Precio: " + precio + " euros");
    }

    @Override
    public String toString() {
        return "Memoria RAM: " + memoriaRam + " GB, Disco duro: " + discoDuro + " GB, Procesador: "
                + procesador + ", Tarjeta gráfica: " + tarjetaGrafica + ", Precio: " + precio + " euros";
    }
}
