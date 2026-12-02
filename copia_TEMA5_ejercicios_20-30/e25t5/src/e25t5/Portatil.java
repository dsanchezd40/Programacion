package e25t5;

public class Portatil extends Ordenador {

    private String marca;
    private double tamanoPantalla;
    private double peso;

    public Portatil() {
        super();
    }

    public Portatil(int memoriaRam, int discoDuro, String procesador, String tarjetaGrafica, double precio,
            String marca, double tamanoPantalla, double peso) {
        super(memoriaRam, discoDuro, procesador, tarjetaGrafica, precio);
        this.marca = marca;
        this.tamanoPantalla = tamanoPantalla;
        this.peso = peso;
    }

    public String obtenerMarca() {
        return marca;
    }

    public void establecerMarca(String marca) {
        this.marca = marca;
    }

    public double obtenerTamanoPantalla() {
        return tamanoPantalla;
    }

    public void establecerTamanoPantalla(double tamanoPantalla) {
        this.tamanoPantalla = tamanoPantalla;
    }

    public double obtenerPeso() {
        return peso;
    }

    public void establecerPeso(double peso) {
        this.peso = peso;
    }

    public void mostrarInformacion() {
        System.out.println("--- PORTÁTIL ---");
        super.mostrarInformacion();
        System.out.println("Marca: " + marca);
        System.out.println("Tamaño de la pantalla: " + tamanoPantalla + " pulgadas");
        System.out.println("Peso: " + peso + " kg");
    }
}
