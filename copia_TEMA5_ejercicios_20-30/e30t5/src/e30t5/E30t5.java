package e30t5;

import java.util.Scanner;

public class E30t5 {

    public static String pedirTexto(Scanner entrada, String mensaje) {
        System.out.println(mensaje);
        return entrada.nextLine();
    }

    // Pide un número entero y lo vuelve a pedir mientras no esté entre min y max
    public static int pedirNumeroEntre(Scanner entrada, String mensaje, int min, int max) {
        System.out.println(mensaje);
        int numero = entrada.nextInt();
        entrada.nextLine();
        while (numero < min || numero > max) {
            System.out.println("Error: el valor debe estar entre " + min + " y " + max + ".");
            System.out.println(mensaje);
            numero = entrada.nextInt();
            entrada.nextLine();
        }
        return numero;
    }

    public static int pedirDia(Scanner entrada) {
        return pedirNumeroEntre(entrada, "Día (1-31): ", 1, 31);
    }

    public static int pedirMes(Scanner entrada) {
        return pedirNumeroEntre(entrada, "Mes (1-12): ", 1, 12);
    }

    public static int pedirAnio(Scanner entrada) {
        return pedirNumeroEntre(entrada, "Año (1900-2016): ", 1900, 2016);
    }

    public static int pedirHora(Scanner entrada) {
        return pedirNumeroEntre(entrada, "Hora (0-23): ", 0, 23);
    }

    public static int pedirMinuto(Scanner entrada) {
        return pedirNumeroEntre(entrada, "Minuto (0-60): ", 0, 60);
    }

    // Pide todos los datos de un examen y lo crea con el constructor por parámetros
    public static Examen pedirExamen(Scanner entrada) {
        String asignatura = pedirTexto(entrada, "Nombre de la asignatura: ");
        String aula = pedirTexto(entrada, "Aula: ");
        int dia = pedirDia(entrada);
        int mes = pedirMes(entrada);
        int anio = pedirAnio(entrada);
        int hora = pedirHora(entrada);
        int minuto = pedirMinuto(entrada);

        Fecha fecha = new Fecha(dia, mes, anio);
        Hora horaExamen = new Hora(hora, minuto);
        return new Examen(asignatura, aula, fecha, horaExamen);
    }

    public static void mostrarExamen(Examen e) {
        System.out.println("Asignatura: " + e.getAsignatura());
        System.out.println("Aula: " + e.getAula());
        System.out.println("Fecha: " + e.getFecha().mostrarConFormato());
        System.out.println("Hora: " + e.getHora().mostrarConFormato());
    }

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("=== EXAMEN 1 ===");
        Examen e1 = pedirExamen(entrada);
        System.out.println("=== EXAMEN 2 ===");
        Examen e2 = pedirExamen(entrada);
        System.out.println("=== EXAMEN 3 ===");
        Examen e3 = pedirExamen(entrada);

        System.out.println();
        System.out.println("--- EXAMEN 1 ---");
        mostrarExamen(e1);
        System.out.println("--- EXAMEN 2 ---");
        mostrarExamen(e2);
        System.out.println("--- EXAMEN 3 ---");
        mostrarExamen(e3);
    }
}
