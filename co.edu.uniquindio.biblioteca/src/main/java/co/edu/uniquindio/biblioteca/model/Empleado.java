package co.edu.uniquindio.biblioteca.model;

public class Empleado {
    private String nombre;
    private String cargo;
    private String salario;
    private int edad;
    private String codigo;

    public Empleado(String nombre,
                    String cargo,
                    String salario,
                    int edad,
                    String codigo) {
        this.nombre = nombre;
        this.cargo = cargo;
        this.salario = salario;
        this.edad = edad;
        this.codigo = codigo;
    }

    public String getNombre() {return nombre;}
    public void setNombre(String nombre) {this.nombre = nombre;}
    public String getCargo() {return cargo;}
    public void setCargo(String cargo) {this.cargo = cargo;}
    public String getSalario() {return salario;}
    public void setSalario(String cedula) {this.salario = salario;}
    public int getEdad() {return edad;}
    public void setEdad(int edad) {this.edad = edad;}
    public String getCodigo() {return codigo;}
    public void setCodigo(String codigo) {this.codigo = codigo;}

    @Override
    public String toString() {
        return "Empleado{" +
                "nombre='" + nombre + '\'' +
                ", cargo='" + cargo + '\'' +
                ", salario='" + salario + '\'' +
                ", edad=" + edad +
                ", codigo='" + codigo + '\'' +
                '}';
    }
}
