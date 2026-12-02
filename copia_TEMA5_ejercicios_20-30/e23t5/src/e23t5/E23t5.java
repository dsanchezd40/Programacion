package e23t5;

public class E23t5 {

    public static void main(String[] args) {
        // Objetos creados con el constructor que recibe los parámetros
        Taxi taxi1 = new Taxi("1234ABC", "Toyota Prius", 122, 5501);
        Autobus autobus1 = new Autobus("5678DEF", "Mercedes Citaro", 299, 60);

        // Objetos creados con el constructor por defecto y rellenados con los set
        Taxi taxi2 = new Taxi();
        taxi2.setMatricula("9012GHI");
        taxi2.setModelo("Skoda Octavia");
        taxi2.setPotenciaCV(150);
        taxi2.setNumeroLicencia(7733);

        Autobus autobus2 = new Autobus();
        autobus2.setMatricula("3456JKL");
        autobus2.setModelo("Volvo 7900");
        autobus2.setPotenciaCV(250);
        autobus2.setNumeroPlazas(45);

        taxi1.mostrarInformacion();
        System.out.println();
        autobus1.mostrarInformacion();
        System.out.println();
        taxi2.mostrarInformacion();
        System.out.println();
        autobus2.mostrarInformacion();
    }
}
