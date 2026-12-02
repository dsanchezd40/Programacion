package e30t5;

import java.util.Scanner;

public class E30t5 {

    public static String pedirTexto(Scanner entrada, String mensaje) {
        System.out.println(mensaje);
        return entrada.nextLine();
    }

    // Pide un número y lo vuelve a pedir mientras no esté entre minimo y maximo
    public static int pedirNumeroEntre(Scanner entrada, String mensaje, int minimo, int maximo) {
        System.out.println(mensaje);
        int numero = entrada.nextInt();
        entrada.nextLine(); // Limpia el salto de línea

        while (numero < minimo || numero > maximo) {
            System.out.println("Error: el valor debe estar entre " + minimo + " y " + maximo + ".");
            System.out.println(mensaje);
            numero = entrada.nextInt();
            entrada.nextLine();
        }
        return numero;
    }

    public static Fecha pedirFecha(Scanner entrada) {
        int dia = pedirNumeroEntre(entrada, "Día: ", 1, 31);
        int mes = pedirNumeroEntre(entrada, "Mes: ", 1, 12);
        int anio = pedirNumeroEntre(entrada, "Año: ", 1900, 2016);
        return new Fecha(dia, mes, anio);
    }

    public static Hora pedirHora(Scanner entrada) {
        int hora = pedirNumeroEntre(entrada, "Hora: ", 0, 23);
        int minuto = pedirNumeroEntre(entrada, "Minuto: ", 0, 60);
        return new Hora(hora, minuto);
    }

    public static Examen pedirExamen(Scanner entrada) {
        String asignatura = pedirTexto(entrada, "Nombre de la asignatura: ");
        String aula = pedirTexto(entrada, "Aula: ");
        Fecha fecha = pedirFecha(entrada);
        Hora hora = pedirHora(entrada);
        return new Examen(asignatura, aula, fecha, hora);
    }

    public static void mostrarExamen(Examen examen) {
        System.out.println("Asignatura: " + examen.getAsignatura());
        System.out.println("Aula: " + examen.getAula());
        System.out.println("Fecha: " + examen.getFecha().mostrarConFormato());
        System.out.println("Hora: " + examen.getHora().mostrarConFormato());
    }

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("=== EXAMEN 1 ===");
        Examen examen1 = pedirExamen(entrada);
        System.out.println("=== EXAMEN 2 ===");
        Examen examen2 = pedirExamen(entrada);
        System.out.println("=== EXAMEN 3 ===");
        Examen examen3 = pedirExamen(entrada);

        System.out.println();
        mostrarExamen(examen1);
        System.out.println();
        mostrarExamen(examen2);
        System.out.println();
        mostrarExamen(examen3);
    }
}
