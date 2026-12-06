package Semana_8.DIP;

public class ProcesadorCompra {
    private MetodoPago metodoPago;
    public ProcesadorCompra(MetodoPago metodoPago) {
        this.metodoPago = metodoPago;
    }
    public void realizarCompra(double monto) {
        if (monto <= 0) {
            throw new IllegalArgumentException("El monto debe ser mayor que 0");
        }else {
            metodoPago.procesarPago(monto);
        }
    }
}
