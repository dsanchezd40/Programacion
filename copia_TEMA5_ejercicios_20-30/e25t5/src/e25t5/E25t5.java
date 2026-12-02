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
        entrada.nextLine();
        return numero;
    }

    public static double pedirDecimal(Scanner entrada, String mensaje) {
        System.out.println(mensaje);
        double numero = entrada.nextDouble();
        entrada.nextLine();
        return numero;
    }

    // La capacidad del disco duro debe ser múltiplo de 5
    public static int pedirDiscoDuro(Scanner entrada) {
        int disco = pedirEntero(entrada, "Capacidad del disco duro en GB (múltiplo de 5): ");
        while (disco % 5 != 0) {
            System.out.println("Error: la capacidad debe ser múltiplo de 5.");
            disco = pedirEntero(entrada, "Capacidad del disco duro en GB (múltiplo de 5): ");
        }
        return disco;
    }

    // El procesador se elige de una lista
    public static String pedirProcesador(Scanner entrada) {
        System.out.println("Elige el modelo de procesador:");
        System.out.println("1.- Intel Core i5");
        System.out.println("2.- Intel Core i7");
        System.out.println("3.- AMD Ryzen 5");
        System.out.println("4.- AMD Ryzen 7");
        int opcion = entrada.nextInt();
        entrada.nextLine();
        while (opcion < 1 || opcion > 4) {
            System.out.println("Error: elige una opción entre 1 y 4.");
            opcion = entrada.nextInt();
            entrada.nextLine();
        }
        String procesador = "";
        if (opcion == 1) {
            procesador = "Intel Core i5";
        } else if (opcion == 2) {
            procesador = "Intel Core i7";
        } else if (opcion == 3) {
            procesador = "AMD Ryzen 5";
        } else {
            procesador = "AMD Ryzen 7";
        }
        return procesador;
    }

    // El precio debe ser mayor que 0
    public static double pedirPrecio(Scanner entrada) {
        double precio = pedirDecimal(entrada, "Precio en euros (mayor que 0): ");
        while (precio <= 0) {
            System.out.println("Error: el precio debe ser mayor que 0.");
            precio = pedirDecimal(entrada, "Precio en euros (mayor que 0): ");
        }
        return precio;
    }

    // El tamaño del monitor debe ser mayor que 14
    public static int pedirMonitor(Scanner entrada) {
        int monitor = pedirEntero(entrada, "Tamaño del monitor en pulgadas (mayor que 14): ");
        while (monitor <= 14) {
            System.out.println("Error: el tamaño debe ser mayor que 14.");
            monitor = pedirEntero(entrada, "Tamaño del monitor en pulgadas (mayor que 14): ");
        }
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

    // Servidor creado con el constructor por defecto y los métodos "establecer..."
    public static Servidor crearServidorVacio(Scanner entrada) {
        Servidor s = new Servidor();
        s.establecerMemoriaRam(pedirEntero(entrada, "Memoria RAM en GB: "));
        s.establecerDiscoDuro(pedirDiscoDuro(entrada));
        s.establecerProcesador(pedirProcesador(entrada));
        s.establecerTarjetaGrafica(pedirTexto(entrada, "Modelo de tarjeta gráfica: "));
        s.establecerPrecio(pedirPrecio(entrada));
        s.establecerTamanoMonitor(pedirMonitor(entrada));
        s.establecerModeloTeclado(pedirTexto(entrada, "Modelo de teclado: "));
        s.establecerModeloRaton(pedirTexto(entrada, "Modelo de ratón: "));
        return s;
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

    // Portátil creado con el constructor por defecto y los métodos "establecer..."
    public static Portatil crearPortatilVacio(Scanner entrada) {
        Portatil p = new Portatil();
        p.establecerMemoriaRam(pedirEntero(entrada, "Memoria RAM en GB: "));
        p.establecerDiscoDuro(pedirDiscoDuro(entrada));
        p.establecerProcesador(pedirProcesador(entrada));
        p.establecerTarjetaGrafica(pedirTexto(entrada, "Modelo de tarjeta gráfica: "));
        p.establecerPrecio(pedirPrecio(entrada));
        p.establecerMarca(pedirTexto(entrada, "Marca: "));
        p.establecerTamanoPantalla(pedirDecimal(entrada, "Tamaño de la pantalla en pulgadas: "));
        p.establecerPeso(pedirDecimal(entrada, "Peso en kg: "));
        return p;
    }

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("=== SERVIDOR 1 ===");
        Servidor s1 = crearServidor(entrada);
        System.out.println("=== SERVIDOR 2 ===");
        Servidor s2 = crearServidor(entrada);
        System.out.println("=== SERVIDOR 3 ===");
        Servidor s3 = crearServidorVacio(entrada);

        System.out.println("=== PORTÁTIL 1 ===");
        Portatil p1 = crearPortatil(entrada);
        System.out.println("=== PORTÁTIL 2 ===");
        Portatil p2 = crearPortatil(entrada);
        System.out.println("=== PORTÁTIL 3 ===");
        Portatil p3 = crearPortatilVacio(entrada);

        System.out.println();
        s1.mostrarInformacion();
        System.out.println();
        s2.mostrarInformacion();
        System.out.println();
        s3.mostrarInformacion();
        System.out.println();
        p1.mostrarInformacion();
        System.out.println();
        p2.mostrarInformacion();
        System.out.println();
        p3.mostrarInformacion();
    }
}
