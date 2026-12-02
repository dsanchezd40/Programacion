package e14t5;

import java.util.Scanner;

public class E14t5 {

    public static void pedirNumero(Numero numero) {
        Scanner sc = new Scanner(System.in);
        System.out.print("¿De qué número quieres la tabla de multiplicar? ");
        numero.setValor(sc.nextInt());
    }

    public static void mostrarTabla(Numero numero) {
        System.out.println("Tabla de multiplicar del " + numero.getValor() + ":");
        for (int i = 1; i <= 10; i++) {
            System.out.println(numero.getValor() + " x " + i + " = " + (numero.getValor() * i));
        }
    }

    public static void main(String[] args) {
        Numero numero = new Numero();
        pedirNumero(numero);
        mostrarTabla(numero);
    }
}
