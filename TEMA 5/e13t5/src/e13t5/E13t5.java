package e13t5;

public class E13t5 {

    public static void repetirSaludo(Saludo saludo, int veces) {
        for (int i = 0; i < veces; i++) {
            mostrarSaludo(saludo);
        }
    }

    public static void mostrarSaludo(Saludo saludo) {
        System.out.println(saludo.getFrase());
    }

    public static void main(String[] args) {
        Saludo saludo = new Saludo("Hola, que tal");
        repetirSaludo(saludo, 5);
    }
}
