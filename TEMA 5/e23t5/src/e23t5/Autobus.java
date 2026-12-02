package e23t5;

public class Autobus extends Vehiculo {

    private int numeroPlazas;

    public Autobus() {
        super();
        this.numeroPlazas = 0;
    }

    public Autobus(String matricula, String modelo, int potenciaCV, int numeroPlazas) {
        super(matricula, modelo, potenciaCV);
        this.numeroPlazas = numeroPlazas;
    }

    public int getNumeroPlazas() {
        return numeroPlazas;
    }

    public void setNumeroPlazas(int numeroPlazas) {
        this.numeroPlazas = numeroPlazas;
    }

    public void mostrarInformacion() {
        System.out.println("--- AUTOBÚS ---");
        super.mostrarInformacion();
        System.out.println("Número de plazas: " + numeroPlazas);
    }

    @Override
    public String toString() {
        return super.toString() + ", Número de plazas: " + numeroPlazas;
    }
}
