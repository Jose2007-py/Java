package Semana_6.Nomina;
public class EmpleadoPorHoras extends Empleado implements Pagable{
    private int horasTrabajadas;
    private double tarifaPorHoras;


    EmpleadoPorHoras(String nombre, int horasTrabajadas, double tarifaPorHoras) {
        super(nombre);
        setHorasTrabajadas(horasTrabajadas);
        setTarifaPorHoras(tarifaPorHoras);
    }
    public int getHorasTrabajadas() {
        return horasTrabajadas;
    }
    public void setHorasTrabajadas(int horasTrabajadas) {
        if (horasTrabajadas <= 0) {
            throw new IllegalArgumentException("Horas trabajadas tiene que ser mayor a 0");
        }
        this.horasTrabajadas = horasTrabajadas;
    }
    public double getTarifaPorHoras() {
        return tarifaPorHoras;
    }
    public void setTarifaPorHoras(double tarifaPorHoras) {
        if (tarifaPorHoras <= 0) {
            throw new IllegalArgumentException("Tarifa por horas tiene que ser mayor a 0");
        }
        this.tarifaPorHoras = tarifaPorHoras;
    }

    @Override
    public double calcularPago() {
        return horasTrabajadas * tarifaPorHoras;
    }
}
