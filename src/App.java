import java.util.Scanner;

public class App {

    public static void main(String[] args){
        Empresa empresa = new Empresa();

        Desarrollador empleado1 = new Desarrollador();
        Gerente empleado2 = new Gerente();
        Desarrollador empleado3 = new Desarrollador();

        empleado1.setNombre("Franco Sibona");
        empleado1.setSueldo(1500000);
        empleado1.setLenguaje("Java");

        empleado2.setNombre("Emilio Carballo");
        empleado2.setSueldo(4000000);
        empleado2.setDepartamento("Sistemas");

        empleado3.setNombre("Matias Figueroa");
        empleado3.setSueldo(1200000);
        empleado3.setLenguaje("JavaScript");

        Empleado[] empleados = {empleado1, empleado2, empleado3};

        empresa.ordenarPorSueldo(empleados);

        for (Empleado empleado : empleados) { 
            empresa.mostrarInformacion(empleado);
        }
        Scanner scanner = new Scanner(System.in);
        System.out.print("\nIngrese el nombre del empleado que desea buscar: ");
        String nombreBuscado = scanner.nextLine();

        
        Empleado encontrado = empresa.buscarPorNombre(empleados, nombreBuscado);

        if (encontrado != null) {
            System.out.println("\nEmpleado encontrado:");
            empresa.mostrarInformacion(encontrado);
        } else {
            System.out.println("\nNo se encontró ningún empleado con ese nombre.");
        }

        scanner.close();
    }
}
