package Semana_7.OCP.Impuestos;

public class ImpuestoRopa implements Impuesto {
    @Override
    public double calcularImpuesto(double precio) {
        return precio + (precio * 0.12);
    }
}
