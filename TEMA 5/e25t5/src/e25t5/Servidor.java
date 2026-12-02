package e25t5;

public class Servidor extends Ordenador {

    private int tamanoMonitor;
    private String modeloTeclado;
    private String modeloRaton;

    public Servidor() {
        super();
        this.tamanoMonitor = 0;
        this.modeloTeclado = "";
        this.modeloRaton = "";
    }

    public Servidor(int memoriaRam, int discoDuro, String procesador, String tarjetaGrafica, double precio,
            int tamanoMonitor, String modeloTeclado, String modeloRaton) {
        super(memoriaRam, discoDuro, procesador, tarjetaGrafica, precio);
        this.tamanoMonitor = tamanoMonitor;
        this.modeloTeclado = modeloTeclado;
        this.modeloRaton = modeloRaton;
    }

    public int obtenerTamanoMonitor() {
        return tamanoMonitor;
    }

    public void establecerTamanoMonitor(int tamanoMonitor) {
        this.tamanoMonitor = tamanoMonitor;
    }

    public String obtenerModeloTeclado() {
        return modeloTeclado;
    }

    public void establecerModeloTeclado(String modeloTeclado) {
        this.modeloTeclado = modeloTeclado;
    }

    public String obtenerModeloRaton() {
        return modeloRaton;
    }

    public void establecerModeloRaton(String modeloRaton) {
        this.modeloRaton = modeloRaton;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("--- SERVIDOR ---");
        super.mostrarInformacion();
        System.out.println("Tamaño del monitor: " + tamanoMonitor + " pulgadas");
        System.out.println("Modelo de teclado: " + modeloTeclado);
        System.out.println("Modelo de ratón: " + modeloRaton);
    }

    @Override
    public String toString() {
        return super.toString() + ", Tamaño del monitor: " + tamanoMonitor + " pulgadas, Teclado: "
                + modeloTeclado + ", Ratón: " + modeloRaton;
    }
}
