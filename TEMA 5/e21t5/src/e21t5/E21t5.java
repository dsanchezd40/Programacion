package e21t5;

import java.util.Scanner;

public class E21t5 {

    public static void mostrarMenu() {
        System.out.println();
        System.out.println("1.- Crear cuenta vacía.");
        System.out.println("2.- Crear cuenta con saldo inicial.");
        System.out.println("3.- Ingresar dinero.");
        System.out.println("4.- Sacar dinero.");
        System.out.println("5.- Ver saldo.");
        System.out.println("6.- Salir.");
        System.out.println("Elige una opción: ");
    }

    public static float pedirCantidad(Scanner entrada, String mensaje) {
        System.out.println(mensaje);
        return entrada.nextFloat();
    }

    public static String pedirClave(Scanner entrada) {
        System.out.println("Introduce la clave de la cuenta: ");
        return entrada.next();
    }

    public static boolean existeCuenta(CuentaClave cuenta) {
        if (cuenta == null) {
            System.out.println("Primero debes crear una cuenta (opción 1 o 2).");
            return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        CuentaClave cuenta = null;
        int opcion;

        do {
            mostrarMenu();
            opcion = entrada.nextInt();

            switch (opcion) {
                case 1:
                    cuenta = new CuentaClave(pedirClave(entrada));
                    System.out.println("Cuenta vacía creada.");
                    break;
                case 2:
                    float saldoInicial = pedirCantidad(entrada, "Introduce el saldo inicial: ");
                    cuenta = new CuentaClave(saldoInicial, pedirClave(entrada));
                    System.out.println("Cuenta creada.");
                    break;
                case 3:
                    if (existeCuenta(cuenta)) {
                        cuenta.ingresar(pedirCantidad(entrada, "Introduce la cantidad a ingresar: "));
                    }
                    break;
                case 4:
                    if (existeCuenta(cuenta)) {
                        cuenta.extraer(pedirCantidad(entrada, "Introduce la cantidad a sacar: "));
                    }
                    break;
                case 5:
                    if (existeCuenta(cuenta)) {
                        System.out.println("Su saldo es de " + cuenta.getSaldo() + " euros.");
                    }
                    break;
                case 6:
                    System.out.println("Fin del programa.");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 6);
    }
}
