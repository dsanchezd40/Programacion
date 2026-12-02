package e25t5;

import java.util.Scanner;

public class E25t5 {

    public static String pedirTexto(Scanner entrada, String mensaje) {
        System.out.println(mensaje);
        return entrada.nextLine();
    }

    public static int pedirEntero(Scanner entrada, String mensaje) {
        System.out.println(mensaje);
        int numero = entrada.nextInt();
        entrada.nextLine(); // Limpia el salto de línea
        return numero;
    }

    public static double pedirDecimal(Scanner entrada, String mensaje) {
        System.out.println(mensaje);
        double numero = entrada.nextDouble();
        entrada.nextLine(); // Limpia el salto de línea
        return numero;
    }

    // La capacidad del disco duro debe ser múltiplo de 5
    public static int pedirDiscoDuro(Scanner entrada) {
        int disco;
        do {
            disco = pedirEntero(entrada, "Capacidad del disco duro en GB (múltiplo de 5): ");
        } while (disco <= 0 || disco % 5 != 0);
        return disco;
    }

    // El procesador se elige de una lista
    public static String pedirProcesador(Scanner entrada) {
        String procesador = "";
        do {
            System.out.println("1.- Intel Core i5");
            System.out.println("2.- Intel Core i7");
            System.out.println("3.- AMD Ryzen 5");
            System.out.println("4.- AMD Ryzen 7");
            int opcion = pedirEntero(entrada, "Elige el procesador: ");

            switch (opcion) {
                case 1:
                    procesador = "Intel Core i5";
                    break;
                case 2:
                    procesador = "Intel Core i7";
                    break;
                case 3:
                    procesador = "AMD Ryzen 5";
                    break;
                case 4:
                    procesador = "AMD Ryzen 7";
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (procesador.equals(""));
        return procesador;
    }

    // El precio debe ser mayor que 0
    public static double pedirPrecio(Scanner entrada) {
        double precio;
        do {
            precio = pedirDecimal(entrada, "Precio en euros (mayor que 0): ");
        } while (precio <= 0);
        return precio;
    }

    // El tamaño del monitor debe ser mayor que 14
    public static int pedirMonitor(Scanner entrada) {
        int monitor;
        do {
            monitor = pedirEntero(entrada, "Tamaño del monitor en pulgadas (mayor que 14): ");
        } while (monitor <= 14);
        return monitor;
    }

    // Servidor creado con el constructor que recibe los parámetros
    public static Servidor crearServidor(Scanner entrada) {
        int ram = pedirEntero(entrada, "Memoria RAM en GB: ");
        int disco = pedirDiscoDuro(entrada);
        String procesador = pedirProcesador(entrada);
        String grafica = pedirTexto(entrada, "Modelo de tarjeta gráfica: ");
        double precio = pedirPrecio(entrada);
        int monitor = pedirMonitor(entrada);
        String teclado = pedirTexto(entrada, "Modelo de teclado: ");
        String raton = pedirTexto(entrada, "Modelo de ratón: ");
        return new Servidor(ram, disco, procesador, grafica, precio, monitor, teclado, raton);
    }

    // Portátil creado con el constructor que recibe los parámetros
    public static Portatil crearPortatil(Scanner entrada) {
        int ram = pedirEntero(entrada, "Memoria RAM en GB: ");
        int disco = pedirDiscoDuro(entrada);
        String procesador = pedirProcesador(entrada);
        String grafica = pedirTexto(entrada, "Modelo de tarjeta gráfica: ");
        double precio = pedirPrecio(entrada);
        String marca = pedirTexto(entrada, "Marca: ");
        double pantalla = pedirDecimal(entrada, "Tamaño de la pantalla en pulgadas: ");
        double peso = pedirDecimal(entrada, "Peso en kg: ");
        return new Portatil(ram, disco, procesador, grafica, precio, marca, pantalla, peso);
    }

    // Asigna los datos a un servidor creado con el constructor por defecto
    public static void rellenarServidor(Scanner entrada, Servidor s) {
        s.establecerMemoriaRam(pedirEntero(entrada, "Memoria RAM en GB: "));
        s.establecerDiscoDuro(pedirDiscoDuro(entrada));
        s.establecerProcesador(pedirProcesador(entrada));
        s.establecerTarjetaGrafica(pedirTexto(entrada, "Modelo de tarjeta gráfica: "));
        s.establecerPrecio(pedirPrecio(entrada));
        s.establecerTamanoMonitor(pedirMonitor(entrada));
        s.establecerModeloTeclado(pedirTexto(entrada, "Modelo de teclado: "));
        s.establecerModeloRaton(pedirTexto(entrada, "Modelo de ratón: "));
    }

    // Asigna los datos a un portátil creado con el constructor por defecto
    public static void rellenarPortatil(Scanner entrada, Portatil p) {
        p.establecerMemoriaRam(pedirEntero(entrada, "Memoria RAM en GB: "));
        p.establecerDiscoDuro(pedirDiscoDuro(entrada));
        p.establecerProcesador(pedirProcesador(entrada));
        p.establecerTarjetaGrafica(pedirTexto(entrada, "Modelo de tarjeta gráfica: "));
        p.establecerPrecio(pedirPrecio(entrada));
        p.establecerMarca(pedirTexto(entrada, "Marca: "));
        p.establecerTamanoPantalla(pedirDecimal(entrada, "Tamaño de la pantalla en pulgadas: "));
        p.establecerPeso(pedirDecimal(entrada, "Peso en kg: "));
    }

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("=== SERVIDOR 1 ===");
        Servidor servidor1 = crearServidor(entrada);
        System.out.println("=== SERVIDOR 2 ===");
        Servidor servidor2 = crearServidor(entrada);
        System.out.println("=== PORTÁTIL 1 ===");
        Portatil portatil1 = crearPortatil(entrada);
        System.out.println("=== PORTÁTIL 2 ===");
        Portatil portatil2 = crearPortatil(entrada);

        System.out.println("=== SERVIDOR 3 ===");
        Servidor servidor3 = new Servidor();
        rellenarServidor(entrada, servidor3);
        System.out.println("=== PORTÁTIL 3 ===");
        Portatil portatil3 = new Portatil();
        rellenarPortatil(entrada, portatil3);

        System.out.println();
        servidor1.mostrarInformacion();
        System.out.println();
        servidor2.mostrarInformacion();
        System.out.println();
        servidor3.mostrarInformacion();
        System.out.println();
        portatil1.mostrarInformacion();
        System.out.println();
        portatil2.mostrarInformacion();
        System.out.println();
        portatil3.mostrarInformacion();
    }
}
