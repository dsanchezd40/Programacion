package e23t5;

public class Taxi extends Vehiculo {

    private int numeroLicencia;

    public Taxi() {
        super();
    }

    public Taxi(String matricula, String modelo, int potenciaCV, int numeroLicencia) {
        super(matricula, modelo, potenciaCV);
        this.numeroLicencia = numeroLicencia;
    }

    public int getNumeroLicencia() {
        return numeroLicencia;
    }

    public void setNumeroLicencia(int numeroLicencia) {
        this.numeroLicencia = numeroLicencia;
    }

    public void mostrarInformacion() {
        System.out.println("--- TAXI ---");
        super.mostrarInformacion();
        System.out.println("Número de licencia: " + numeroLicencia);
    }
}
