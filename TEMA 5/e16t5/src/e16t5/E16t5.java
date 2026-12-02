package e16t5;

import java.util.Scanner;

public class E16t5 {

    public static Alumno crearAlumno(Scanner sc, int numero) {
        System.out.println("--- Alumno " + numero + " ---");
        System.out.print("Nombre: ");
        String nombre = sc.next();
        System.out.print("Nota (0-10): ");
        int nota = sc.nextInt();
        return new Alumno(nombre, nota);
    }

    public static boolean notaValida(Alumno a) {
        return a.getNota() >= 0 && a.getNota() <= 10;
    }

    public static String calcularCalificacion(Alumno a) {
        if (a.getNota() <= 4) {
            return "Suspenso";
        } else if (a.getNota() <= 6) {
            return "Bien";
        } else if (a.getNota() <= 8) {
            return "Notable";
        } else {
            return "Sobresaliente";
        }
    }

    public static void mostrarCalificacion(Alumno a) {
        if (notaValida(a)) {
            System.out.println(a.getNombre() + " (nota " + a.getNota() + "): " + calcularCalificacion(a));
        } else {
            System.out.println("ERROR: la nota de " + a.getNombre() + " (" + a.getNota() + ") no está entre 0 y 10.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Alumno a1 = crearAlumno(sc, 1);
        Alumno a2 = crearAlumno(sc, 2);
        Alumno a3 = crearAlumno(sc, 3);

        System.out.println();
        mostrarCalificacion(a1);
        mostrarCalificacion(a2);
        mostrarCalificacion(a3);
    }
}
