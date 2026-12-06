package Semana_6.Nomina;

public class Main {
    public static void procesarPago(Pagable persona) {
        System.out.println(persona.calcularPago());
    }
    public static void main(String[] args) {
        Pagable empleado1 = new EmpleadoPorHoras("Carlos", 40, 15000);
        Pagable empleado2 = new EmpleadoTiempoCompleto("Ana", 2500000, 300000);
        procesarPago(empleado1);
        procesarPago(empleado2);

    }
}
