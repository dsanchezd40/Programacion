package e24t5;

public class E24t5 {

    public static void main(String[] args) {
        ProductoFresco fresco = new ProductoFresco("10/12/2026", 101, "01/12/2026", "España");
        ProductoRefrigerado refrigerado = new ProductoRefrigerado("30/12/2026", 202, "ORG-ES-4417");
        ProductoCongelado congelado = new ProductoCongelado("15/06/2027", 303, -18);

        fresco.mostrarInformacion();
        System.out.println();
        refrigerado.mostrarInformacion();
        System.out.println();
        congelado.mostrarInformacion();
    }
}
