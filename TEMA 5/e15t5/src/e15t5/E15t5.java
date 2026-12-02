package e15t5;

public class E15t5 {

    public static void mostrarEmpleado(Empleado e, int numeroEmpleado) {
        System.out.println("EMPLEADO " + numeroEmpleado + ":");
        System.out.println("Nombre: " + e.getNombre());
        System.out.println("Salario: " + e.getSalario());
        System.out.println("Dirección:");
        System.out.println();
        System.out.println("Calle: " + e.getDireccion().getCalle());
        System.out.println("Número: " + e.getDireccion().getNumero());
        System.out.println("Puerta: " + e.getDireccion().getPiso());
        System.out.println("Ciudad: " + e.getDireccion().getCiudad());
    }

    public static void main(String[] args) {
        Direccion d1 = new Direccion("Calle Mayor", 12, "3A", "Plasencia");
        Direccion d2 = new Direccion("Avenida de España", 45, "1B", "Cáceres");
        Direccion d3 = new Direccion("Calle del Sol", 7, "2C", "Badajoz");

        Empleado e1 = new Empleado("Ana López", 1500, d1);
        Empleado e2 = new Empleado("Luis Gómez", 1800, d2);
        Empleado e3 = new Empleado("Marta Ruiz", 2100, d3);

        mostrarEmpleado(e1, 1);
        mostrarEmpleado(e2, 2);
        mostrarEmpleado(e3, 3);
    }
}
