package e30t5;

public class Fecha {

    private int dia;
    private int mes;
    private int anio;

    public Fecha(int dia, int mes, int anio) {
        this.dia = dia;
        this.mes = mes;
        this.anio = anio;
    }

    public int getDia() {
        return dia;
    }

    public int getMes() {
        return mes;
    }

    public int getAnio() {
        return anio;
    }

    // Devuelve la fecha con el formato dd/mm/aaaa
    public String mostrarConFormato() {
        String d = "" + dia;
        String m = "" + mes;
        if (dia < 10) {
            d = "0" + dia;
        }
        if (mes < 10) {
            m = "0" + mes;
        }
        return d + "/" + m + "/" + anio;
    }
}
