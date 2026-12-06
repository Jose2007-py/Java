package Semana_8.DIP;

public class PagoTarjeta implements MetodoPago {
    private String numeroTarjeta;
    public PagoTarjeta(String numeroTarjeta) {
        this.numeroTarjeta = numeroTarjeta;
    }
    @Override
    public void procesarPago(double monto) {
        System.out.println("Cobrando $" + monto + " a la tarjeta " + this.numeroTarjeta);
    }
}
