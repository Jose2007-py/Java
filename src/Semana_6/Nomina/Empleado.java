package Semana_6.Nomina;

public class Empleado {
    private String nombre;

    Empleado(String nombre) {
        setNombre(nombre);

    }
    private void validarNombre(String nombre) {
        if (nombre==null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre es obligatorio");
        }
    }
    private void validarSalario(double salario) {
        if (salario<0) {
            throw new IllegalArgumentException("El salario tiene que ser mayor a 0");
        }
    }

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        validarNombre(nombre);
        this.nombre = nombre;
    }






}
