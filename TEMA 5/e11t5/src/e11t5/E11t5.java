package e11t5;

import java.util.Scanner;

public class E11t5 {

    public static void pedirValores(Scanner sc, Numero n1, Numero n2) {
        System.out.print("Introduce el primer número: ");
        n1.setValor(sc.nextInt());
        System.out.print("Introduce el segundo número: ");
        n2.setValor(sc.nextInt());
    }

    public static void sumar(Numero n1, Numero n2) {
        
        System.out.println("El primer número no es mayor que 10, se suman:");
        int resultado = n1.getValor() + n2.getValor();
        System.out.println(n1.getValor() + " + " + n2.getValor() + " = " + resultado);
    }

    public static void multiplicar(Numero n1, Numero n2) {
        
        System.out.println("El primer número es mayor que 10, se multiplican:");
        int resultado = n1.getValor() * n2.getValor();
        System.out.println(n1.getValor() + " * " + n2.getValor() + " = " + resultado);
    }

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        Numero n1 = new Numero();
        Numero n2 = new Numero();

        pedirValores(entrada, n1, n2);

        if (n1.getValor() > 10) {
            multiplicar(n1, n2);
        } else {
            sumar(n1, n2);
        }
    }
}
