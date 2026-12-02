package e30t5;

public class Hora {

    private int hora;
    private int minuto;

    public Hora() {
        this.hora = 0;
        this.minuto = 0;
    }

    public Hora(int hora, int minuto) {
        this.hora = hora;
        this.minuto = minuto;
    }

    public int getHora() {
        return hora;
    }

    public void setHora(int hora) {
        this.hora = hora;
    }

    public int getMinuto() {
        return minuto;
    }

    public void setMinuto(int minuto) {
        this.minuto = minuto;
    }

    // Devuelve la hora con el formato hh:mm
    public String mostrarConFormato() {
        String textoHora = "" + hora;
        String textoMinuto = "" + minuto;
        if (hora < 10) {
            textoHora = "0" + hora;
        }
        if (minuto < 10) {
            textoMinuto = "0" + minuto;
        }
        return textoHora + ":" + textoMinuto;
    }

    @Override
    public String toString() {
        return "Hora: " + mostrarConFormato();
    }
}
