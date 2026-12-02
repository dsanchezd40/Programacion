package e17t5;

import java.util.Scanner;

public class E17t5 {

    // Devuelve 2,5 si acierta y 0 si falla
    public static double preguntar(Scanner entrada, Enunciado e) {
        System.out.println(e.getPregunta());
        System.out.print("Tu respuesta: ");
        String respuesta = entrada.nextLine();

        if (respuesta.equalsIgnoreCase(e.getRespuesta())) {
            System.out.println("¡Correcto!");
            System.out.println();
            return 2.5;
        } else {
            System.out.println("Incorrecto. La respuesta correcta es: " + e.getRespuesta());
            System.out.println();
            return 0;
        }
    }

    public static void mostrarNota(double nota) {
        System.out.println("Tu nota final es: " + nota);
    }

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        Enunciado e1 = new Enunciado("¿Cuál es la capital de España?", "Madrid");
        Enunciado e2 = new Enunciado("¿Quién descubrió América?", "Colón");
        Enunciado e3 = new Enunciado("¿Cuál es el río más largo de España?", "Tajo");
        Enunciado e4 = new Enunciado("¿Cuántos días tiene una semana?", "7");

        double nota = 0;
        nota = nota + preguntar(entrada, e1);
        nota = nota + preguntar(entrada, e2);
        nota = nota + preguntar(entrada, e3);
        nota = nota + preguntar(entrada, e4);

        mostrarNota(nota);
    }
}
