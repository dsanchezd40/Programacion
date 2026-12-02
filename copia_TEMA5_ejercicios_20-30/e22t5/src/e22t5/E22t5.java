package e22t5;

import java.util.Scanner;

public class E22t5 {

    public static void mostrarMenu(Producto p1, Producto p2, Producto p3) {
        System.out.println();
        System.out.println("-- Bienvenido a mi Tienda de Mascotas --");
        System.out.println("Pulse 1 para comprar " + p1.getNombre() + " cuyo precio es de " + p1.getPrecio()
                + " euros y el stock es de " + p1.getStock() + " unidades.");
        System.out.println("Pulse 2 para comprar " + p2.getNombre() + " cuyo precio es de " + p2.getPrecio()
                + " euros y el stock es de " + p2.getStock() + " unidades.");
        System.out.println("Pulse 3 para comprar " + p3.getNombre() + " cuyo precio es de " + p3.getPrecio()
                + " euros y el stock es de " + p3.getStock() + " unidades.");
    }

    // Muestra el menú, gestiona la compra y devuelve el importe total
    public static double comprar(Producto p1, Producto p2, Producto p3, Scanner entrada) {
        double total = 0;
        boolean seguir = true;

        while (seguir) {
            mostrarMenu(p1, p2, p3);
            int opcion = entrada.nextInt();
            Producto elegido = null;

            if (opcion == 1) {
                elegido = p1;
            } else if (opcion == 2) {
                elegido = p2;
            } else if (opcion == 3) {
                elegido = p3;
            }

            if (elegido == null) {
                System.out.println("Opción no válida.");
            } else {
                System.out.println("Ha elegido comprar " + elegido.getNombre() + ".");
                System.out.println("¿Cuántas unidades desea?");
                int unidades = entrada.nextInt();

                if (elegido.hayStock(unidades)) {
                    elegido.restarStock(unidades);
                    total = total + unidades * elegido.getPrecio();
                    System.out.println("Venta realizada con éxito.");
                    System.out.println("¿Desea comprar otro producto? (si/no)");
                    String respuesta = entrada.next();
                    if (!respuesta.equals("si")) {
                        seguir = false;
                    }
                } else {
                    System.out.println("Lo sentimos, solo tenemos disponibles " + elegido.getStock() + " unidades.");
                }
            }
        }
        return total;
    }

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        Producto p1 = new Producto("Peces", 10, 40);
        Producto p2 = new Producto("Tortugas", 4, 8);
        Producto p3 = new Producto("Canarios", 15, 4);

        double total = comprar(p1, p2, p3, entrada);

        System.out.println("El total de su compra asciende a " + total + " Euros.");
        System.out.println("Muchas gracias. Vuelva cuando quiera.");
    }
}
