package Semana_6.Nomina;

public class EmpleadoTiempoCompleto extends Empleado implements Pagable{
    private double salario;
    private double bono;

    EmpleadoTiempoCompleto(String nombre, double salario, double bono) {
        super(nombre);
        setBono(bono);
        setSalario(salario);
    }
    public double getBono() {
        return bono;
    }
    public void setBono(double bono) {
        if (bono <= 0) {
            throw new IllegalArgumentException("El bono tiene que ser mayor a 0");
        }
        this.bono = bono;
    }

    public double getSalario() {
        return salario;
    }
    public void setSalario(double salario) {
        if (salario <= 0) {
            throw new IllegalArgumentException("El salario tiene que ser mayor a 0");
        }
        this.salario = salario;
    }

    @Override
    public double calcularPago() {
        return salario+bono;
    }
}


