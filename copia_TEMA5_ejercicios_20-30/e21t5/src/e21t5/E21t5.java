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
        System.out.println("Introduce la clave que quieres asociar a la cuenta: ");
        return entrada.next();
    }

    // Pregunta en qué cuenta se quiere operar y devuelve su posición en el array (-1 si no hay cuentas)
    public static int pedirCuenta(Scanner entrada, int totalCuentas) {
        if (totalCuentas == 0) {
            System.out.println("Primero debes crear una cuenta (opción 1 o 2).");
            return -1;
        }
        System.out.println("¿En qué cuenta? (1-" + totalCuentas + "): ");
        int numero = entrada.nextInt();
        while (numero < 1 || numero > totalCuentas) {
            System.out.println("Cuenta no válida. Elige un número entre 1 y " + totalCuentas + ": ");
            numero = entrada.nextInt();
        }
        return numero - 1;
    }

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        CuentaClave[] cuentas = new CuentaClave[10];
        int totalCuentas = 0;
        int opcion = 0;

        while (opcion != 6) {
            mostrarMenu();
            opcion = entrada.nextInt();

            if (opcion == 1 || opcion == 2) {
                if (totalCuentas == cuentas.length) {
                    System.out.println("No se pueden crear más cuentas.");
                } else {
                    if (opcion == 1) {
                        String clave = pedirClave(entrada);
                        cuentas[totalCuentas] = new CuentaClave(clave);
                    } else {
                        float saldoInicial = pedirCantidad(entrada, "Introduce el saldo inicial: ");
                        String clave = pedirClave(entrada);
                        cuentas[totalCuentas] = new CuentaClave(saldoInicial, clave);
                    }
                    totalCuentas++;
                    System.out.println("Cuenta número " + totalCuentas + " creada con saldo "
                            + cuentas[totalCuentas - 1].getSaldo() + ".");
                }
            } else if (opcion >= 3 && opcion <= 5) {
                int pos = pedirCuenta(entrada, totalCuentas);
                if (pos != -1) {
                    if (opcion == 3) {
                        float cantidad = pedirCantidad(entrada, "Introduce la cantidad a ingresar: ");
                        cuentas[pos].ingresar(cantidad);
                    } else if (opcion == 4) {
                        float cantidad = pedirCantidad(entrada, "Introduce la cantidad a sacar: ");
                        cuentas[pos].extraer(cantidad);
                    } else {
                        System.out.println("El saldo de la cuenta " + (pos + 1) + " es: "
                                + cuentas[pos].getSaldo() + " euros.");
                    }
                }
            } else if (opcion != 6) {
                System.out.println("Opción no válida.");
            }
        }
        System.out.println("Fin del programa.");
    }
}
