package e18t5;

import java.util.Scanner;

public class E18t5 {

    public static void mostrarMenu() {
        System.out.println();
        System.out.println("1.- Sumar los números.");
        System.out.println("2.- Restar los números.");
        System.out.println("3.- Multiplicar los números.");
        System.out.println("4.- Dividir los números.");
        System.out.println("5.- Salir del programa.");
        System.out.print("Elige una opción: ");
    }

    public static void ejecutarOpcion(int opcion, Numero n1, Numero n2) {
        switch (opcion) {
            case 1:
                System.out.println("Resultado: " + sumar(n1, n2));
                break;
            case 2:
                System.out.println("Resultado: " + restar(n1, n2));
                break;
            case 3:
                System.out.println("Resultado: " + multiplicar(n1, n2));
                break;
            case 4:
                dividir(n1, n2);
                break;
            case 5:
                System.out.println("Saliendo...");
                break;
            default:
                System.out.println("Opción no válida.");
        }
    }

    public static int sumar(Numero n1, Numero n2) {
        return n1.getValor() + n2.getValor();
    }

    public static int restar(Numero n1, Numero n2) {
        return n1.getValor() - n2.getValor();
    }

    public static int multiplicar(Numero n1, Numero n2) {
        return n1.getValor() * n2.getValor();
    }

    public static void dividir(Numero n1, Numero n2) {
        try {
            int resultado = n1.getValor() / n2.getValor();
            System.out.println("Resultado: " + resultado);
        } catch (ArithmeticException e) {
            System.out.println("Error: no se puede dividir entre 0.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce el primer número: ");
        Numero n1 = new Numero(sc.nextInt());
        System.out.print("Introduce el segundo número: ");
        Numero n2 = new Numero(sc.nextInt());

        int opcion;
        do {
            mostrarMenu();
            opcion = sc.nextInt();
            ejecutarOpcion(opcion, n1, n2);
        } while (opcion != 5);
    }
}
