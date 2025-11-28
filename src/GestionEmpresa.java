public class GestionEmpresa {
    private static Empleado[] empleados = new Empleado[10];
    private static int contador = 0;

    public static void contratarEmpleado(String nombre, double salario, String departamento) {
        if (contador < empleados.length) {
            empleados[contador] = new Empleado(nombre, salario, departamento);
            contador++;
            System.out.println("Empleado " + nombre + " Contratado");
        } else {
            System.out.println("No puedes contratar mas empleados");
        }
    }

    public static void mostrarEmpleados() {
        System.out.println("\n--- Lista de Empleados ---");
        if (contador == 0){
            System.out.println("No hay empleados registrados");
        } else {
            for (int i = 0; i < contador; i++){
                System.out.println(empleados[i]);
            }
        }
    }

    public static double calcularNominaTotal() {
        double total = 0;
        for (int i = 0; i < contador; i++) {
            total += empleados[i].getSalario();
        }
        return total;
    }

    public static void buscarEmpleado(String nombre) {
        System.out.println("\nBuscando empleado: " + nombre);
        boolean encontrado = false;

        for (int i = 0; i < contador; i++) {
            if (empleados[i].getNombre().equalsIgnoreCase(nombre)){
                System.out.println("Empleado encontrado: " + empleados[i]);
                encontrado = true;
                break;
            }
        }

        if (!encontrado){
            System.out.println("No hay ningun empleado con este nombre");
        }
    }
}
