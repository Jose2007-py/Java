package Semana_8.DIP;

public class Main {
    public static void main(String[] args) {
        MetodoPago pagoNequi=new PagoNequi("3022209526");
        MetodoPago pagoTarjeta=new PagoTarjeta("1478515166");
        ProcesadorCompra procesador=new ProcesadorCompra(pagoNequi);
        procesador.realizarCompra(200);
    }
}
