package e19t5;

import java.util.Scanner;

public class E19t5 {

    public static String pedirNombre(Empleado e1){
        Scanner entrada = new Scanner(System.in);
        System.out.println("Introduce el nombre del empleado: ");
        return entrada.nextLine();
    }
    
    public static int pedirHoras(Empleado e1){
        Scanner entrada = new Scanner(System.in);
        System.out.println("Introduce el numero de horas del empleado: ");
        return entrada.nextInt();
    }
    
    public static double pedirTarifa(Empleado e1){
        Scanner entrada = new Scanner(System.in);
        System.out.println("Introduce el nombre del primer empleado: ");
        return entrada.nextDouble();
    }
    
    //////////////////
    
    public static String pedirNombre2(Empleado e2){
        Scanner entrada = new Scanner(System.in);
        System.out.println("Introduce el nombre del empleado: ");
        return entrada.nextLine();
    }
    
    public static int pedirHoras2(Empleado e2){
        Scanner entrada = new Scanner(System.in);
        System.out.println("Introduce el numero de horas del empleado: ");
        return entrada.nextInt();
    }
    
    public static double pedirTarifa2(Empleado e2){
        Scanner entrada = new Scanner(System.in);
        System.out.println("Introduce el nombre del primer empleado: ");
        return entrada.nextDouble();
    }
    
    //////////////////////
   
    public static String pedirNombre3(Empleado e3){
        Scanner entrada = new Scanner(System.in);
        System.out.println("Introduce el nombre del empleado: ");
        return entrada.nextLine();
    }
    
    public static int pedirHoras3(Empleado e3){
        Scanner entrada = new Scanner(System.in);
        System.out.println("Introduce el numero de horas del empleado: ");
        return entrada.nextInt();
    }
    
    public static double pedirTarifa3(Empleado e3){
        Scanner entrada = new Scanner(System.in);
        System.out.println("Introduce la tarifa del empleado: ");
        return entrada.nextDouble();
    }
    
    public static double calcularSueldo(Empleado e) {
        if (e.getHoras() <= 40) {
            return e.getHoras() * e.getTarifa();
        } else {
            double normales = 40 * e.getTarifa();
            double extra = (e.getHoras() - 40) * e.getTarifa() * 1.5;
            return normales + extra;
        }
    }

    public static void mostrarSueldo(Empleado e) {
        System.out.println(e.getNombre() + " trabajó " + e.getHoras() + " horas, cobra " + e.getTarifa()
                + " euros la hora por lo que le corresponde un sueldo de " + calcularSueldo(e) + " euros.");
    }

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("--- Empleado 1 ---");
        Empleado e1 = new Empleado();
        pedirNombre(e1);
        pedirHoras(e1);
        pedirTarifa(e1);
        System.out.println("--- Empleado 2 ---");
        Empleado e2 = new Empleado();
        pedirNombre(e2);
        pedirHoras(e2);
        pedirTarifa(e2);
        System.out.println("--- Empleado 3 ---");
        Empleado e3 = new Empleado();
        pedirNombre(e3);
        pedirHoras(e3);
        pedirTarifa(e3);

        System.out.println();
        mostrarSueldo(e1);
        mostrarSueldo(e2);
        mostrarSueldo(e3);
    }
}
