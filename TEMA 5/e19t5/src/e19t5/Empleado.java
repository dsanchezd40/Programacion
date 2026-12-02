package e19t5;

import java.util.Scanner;

public class Empleado {
    private String nombre;
    private int horas;
    private double tarifa;
    
    public Empleado() {
       this.nombre = "";
       this.horas = 0;
       this.tarifa = 0;
    }

    public Empleado(String nombre, int horas, double tarifa) {
       this.nombre = nombre;
       this.horas = horas;
       this.tarifa = tarifa;
    }
    
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getHoras() {
        return horas;
    }

    public void setHoras(int horas) {
        this.horas = horas;
    }

    public double getTarifa() {
        return tarifa;
    }

    public void setTarifa(double tarifa) {
        this.tarifa = tarifa;
    }
    
}
