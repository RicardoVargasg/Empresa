public class Empleado {
    private String nombre;
    private double salario;
    private String departamento;

    public Empleado(String departamento, String nombre, double salario) {
        this.departamento = departamento;
        this.nombre = nombre;
        this.salario = salario;
    }

    public String getDepartamento() {
        return departamento;
    }

    public String getNombre() {
        return nombre;
    }

    public double getSalario() {
        return salario;
    }

    @Override
    public String toString() {
        return "Empleado{"+
                "nombre: " + nombre + "/ " +
                ", salario: " + salario +
                ", departamento: " + departamento + "/ " +
                "}";
    }
}
