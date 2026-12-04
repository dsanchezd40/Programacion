package e32t5;

import java.util.Scanner;

public class E32t5 {

    public static int pedirNumero(Scanner entrada, String mensaje) {
        System.out.println(mensaje);
        return entrada.nextInt();
    }

    // Método recursivo: suma a y b restando 1 a b (o sumándole 1 si es negativo)
    // en cada llamada, hasta que b llega a 0 (caso base)
    public static int sumar(int a, int b) {
        if (b == 0) {
            return a;
        } else if (b > 0) {
            return sumar(a + 1, b - 1);
        } else {
            return sumar(a - 1, b + 1);
        }
    }

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        Numero n1 = new Numero(pedirNumero(entrada, "Introduce el primer número: "));
        Numero n2 = new Numero(pedirNumero(entrada, "Introduce el segundo número: "));

        int resultado = sumar(n1.getValor(), n2.getValor());

        System.out.println("La suma de " + n1.getValor() + " y " + n2.getValor() + " es " + resultado + ".");
    }
}
