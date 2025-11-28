public class GestionEmpresaMain {
    public static void main (String[] args) {

        GestionEmpresa.contratarEmpleado("Alberto Gomez", 1500, "Ventas");
        GestionEmpresa.contratarEmpleado("Valeria Vasquez", 1900, "Informatica");
        GestionEmpresa.contratarEmpleado("Victor Torres", 2300, "Producción");
        GestionEmpresa.contratarEmpleado("Daniel de Pablos", 1900, "Informatica");

        GestionEmpresa.mostrarEmpleados();

        double nomina = GestionEmpresa.calcularNominaTotal();
        System.out.println("\nNomina total de la empresa: " + nomina + " €");

        GestionEmpresa.buscarEmpleado("Alberto Gomez");
        GestionEmpresa.buscarEmpleado("Manuel");
    }
}