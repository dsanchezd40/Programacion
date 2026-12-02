package e10t5;

import java.util.Scanner;

public class E10t5 {

    public static Numero pedirNumero(Scanner sc, int posicion) {
        System.out.print("Introduce el número " + posicion + ": ");
        return new Numero(sc.nextInt());
    }

    // Si a es mayor que b, intercambia sus valores
    public static void intercambiarSiMayor(Numero a, Numero b) {
        if (a.getValor() > b.getValor()) {
            int aux = a.getValor();
            a.setValor(b.getValor());
            b.setValor(aux);
        }
    }

    // Método de la burbuja con 4 objetos
    public static void ordenar(Numero n1, Numero n2, Numero n3, Numero n4) {
        intercambiarSiMayor(n1, n2);
        intercambiarSiMayor(n2, n3);
        intercambiarSiMayor(n3, n4);

        intercambiarSiMayor(n1, n2);
        intercambiarSiMayor(n2, n3);

        intercambiarSiMayor(n1, n2);
    }

    public static void mostrar(Numero n1, Numero n2, Numero n3, Numero n4) {
        System.out.println("Números ordenados de menor a mayor:");
        System.out.println(n1.getValor() + " " + n2.getValor() + " " + n3.getValor() + " " + n4.getValor());
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Numero n1 = pedirNumero(sc, 1);
        Numero n2 = pedirNumero(sc, 2);
        Numero n3 = pedirNumero(sc, 3);
        Numero n4 = pedirNumero(sc, 4);

        ordenar(n1, n2, n3, n4);
        mostrar(n1, n2, n3, n4);
    }
}
