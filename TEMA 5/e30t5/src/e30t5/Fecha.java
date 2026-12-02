package e30t5;

public class Fecha {

    private int dia;
    private int mes;
    private int anio;

    public Fecha() {
        this.dia = 1;
        this.mes = 1;
        this.anio = 1900;
    }

    public Fecha(int dia, int mes, int anio) {
        this.dia = dia;
        this.mes = mes;
        this.anio = anio;
    }

    public int getDia() {
        return dia;
    }

    public void setDia(int dia) {
        this.dia = dia;
    }

    public int getMes() {
        return mes;
    }

    public void setMes(int mes) {
        this.mes = mes;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    // Devuelve la fecha con el formato dd/mm/aaaa
    public String mostrarConFormato() {
        String textoDia = "" + dia;
        String textoMes = "" + mes;
        if (dia < 10) {
            textoDia = "0" + dia;
        }
        if (mes < 10) {
            textoMes = "0" + mes;
        }
        return textoDia + "/" + textoMes + "/" + anio;
    }

    @Override
    public String toString() {
        return "Fecha: " + mostrarConFormato();
    }
}
