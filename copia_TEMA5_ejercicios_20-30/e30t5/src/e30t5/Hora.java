package e30t5;

public class Hora {

    private int hora;
    private int minuto;

    public Hora(int hora, int minuto) {
        this.hora = hora;
        this.minuto = minuto;
    }

    public int getHora() {
        return hora;
    }

    public int getMinuto() {
        return minuto;
    }

    // Devuelve la hora con el formato hh:mm
    public String mostrarConFormato() {
        String h = "" + hora;
        String m = "" + minuto;
        if (hora < 10) {
            h = "0" + hora;
        }
        if (minuto < 10) {
            m = "0" + minuto;
        }
        return h + ":" + m;
    }
}
