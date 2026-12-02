package e20t5;

import java.util.Scanner;

public class E20t5 {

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
        Cuenta[] cuentas = new Cuenta[10];
        int totalCuentas = 0;
        int opcion = 0;

        while (opcion != 6) {
            mostrarMenu();
            opcion = entrada.nextInt();
            
            switch (opcion){
                case 1:
                case 2:
                    if (totalCuentas == cuentas.length) {
                    System.out.println("No se pueden crear más cuentas.");
                } else {
                    if (opcion == 1) {
                        cuentas[totalCuentas] = new Cuenta();
                    } else {
                        float saldoInicial = pedirCantidad(entrada, "Introduce el saldo inicial: ");
                        cuentas[totalCuentas] = new Cuenta(saldoInicial);
                    }
                    totalCuentas++;
                    System.out.println("Cuenta número " + totalCuentas + " creada con saldo "
                            + cuentas[totalCuentas - 1].getSaldo() + ".");
                }
                    break;
                case 3:
                    int pos = pedirCuenta(entrada, totalCuentas);
                    float cantidad = pedirCantidad(entrada, "Introduce la cantidad a ingresar: ");
                    cuentas[pos].ingresar(cantidad);
                    break;
                case 4:
                    pos = pedirCuenta(entrada, totalCuentas);
                    cantidad = pedirCantidad(entrada, "Introduce la cantidad a ingresar: ");
                    cuentas[pos].extraer(cantidad);
                    break;
                case 5:
                    pos = pedirCuenta(entrada, totalCuentas);
                    System.out.println("El saldo de la cuenta " + (pos + 1) + " es: " + 
                            cuentas(pos).getSaldo() + " euros.");
                case 6:
                    System.out.println("Saliendo...");
                    System.out.println("Opción no válida.");
            
        }
        
    }
}
