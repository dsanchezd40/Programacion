package e12t5;

import java.util.Scanner;

public class E12t5 {

    public static double calcularHipotenusa(Triangulo t) {
        return Math.sqrt(t.getCateto1() * t.getCateto1() + t.getCateto2() * t.getCateto2());
    }

    public static void mostrarResultados(Triangulo t, double hipotenusa) {
        System.out.println("Cateto 1: " + t.getCateto1());
        System.out.println("Cateto 2: " + t.getCateto2());
        System.out.println("La hipotenusa mide: " + hipotenusa);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Longitud del cateto 1: ");
        double c1 = sc.nextDouble();
        System.out.print("Longitud del cateto 2: ");
        double c2 = sc.nextDouble();

        Triangulo t = new Triangulo(c1, c2);
        double hipotenusa = calcularHipotenusa(t);
        mostrarResultados(t, hipotenusa);
    }
}
