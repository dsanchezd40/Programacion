package e22t5;

import java.util.Scanner;

public class E22t5 {

    public static void mostrarOpcion(int numero, Producto p) {
        System.out.println("Pulse " + numero + " para comprar " + p.getNombre() + " cuyo precio es de "
                + p.getPrecio() + " euros y el stock es de " + p.getStock() + " unidades.");
    }

    public static void mostrarMenu(Producto p1, Producto p2, Producto p3) {
        System.out.println();
        mostrarOpcion(1, p1);
        mostrarOpcion(2, p2);
        mostrarOpcion(3, p3);
    }

    public static int venderProducto(Scanner entrada, Producto p) {
        System.out.println("Ha elegido comprar " + p.getNombre() + ".");
        System.out.println("¿Cuántas unidades desea?");
        int unidades = entrada.nextInt();

        while (unidades <= 0) {
            System.out.println("Las unidades deben ser mayores que 0. ¿Cuántas unidades desea?");
            unidades = entrada.nextInt();
        }

        if (!p.comprobarStock(unidades)) {
            System.out.println("Lo sentimos, solo tenemos disponibles " + p.getStock() + " unidades.");
            return 0;
        }
        p.actualizarStock(unidades);
        System.out.println("Venta realizada con éxito.");
        return unidades * p.getPrecio();
    }

    public static int comprar(Scanner entrada, Producto p1, Producto p2, Producto p3) {
        int total = 0;
        boolean seguir = true;

        while (seguir) {
            mostrarMenu(p1, p2, p3);
            int opcion = entrada.nextInt();
            int importe = 0;

            switch (opcion) {
                case 1:
                    importe = venderProducto(entrada, p1);
                    break;
                case 2:
                    importe = venderProducto(entrada, p2);
                    break;
                case 3:
                    importe = venderProducto(entrada, p3);
                    break;
                default:
                    System.out.println("Opción no válida.");
            }

            // Si no se ha vendido nada, se vuelve a mostrar el menú
            if (importe > 0) {
                total = total + importe;
                System.out.println("¿Desea comprar otro producto? (si/no)");
                seguir = entrada.next().equalsIgnoreCase("si");
            }
        }
        return total;
    }

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        Producto peces = new Producto("Peces", 10, 40);
        Producto tortugas = new Producto("Tortugas", 4, 8);
        Producto canarios = new Producto("Canarios", 15, 4);

        System.out.println("-- Bienvenido a mi Tienda de Mascotas --");
        int total = comprar(entrada, peces, tortugas, canarios);

        System.out.println("El total de la es " + total + " Euros.");
        System.out.println("Muchas gracias. Vuelva cuando quiera.");
    }
}
