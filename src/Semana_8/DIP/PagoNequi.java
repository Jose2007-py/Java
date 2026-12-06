package Semana_8.DIP;

public class PagoNequi implements MetodoPago {
    private String numeroCelular;
    public PagoNequi(String numeroCelular) {
        this.numeroCelular = numeroCelular;
    }
    @Override
    public void procesarPago(double monto) {
        System.out.println("Pagando $" + monto + " desde Nequi al número " + this.numeroCelular);    }
}
