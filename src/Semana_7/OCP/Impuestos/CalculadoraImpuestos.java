package Semana_7.OCP.Impuestos;

public class CalculadoraImpuestos  {
    public double calcularPrecio(Impuesto impuesto, double precio) {
    return impuesto.calcularImpuesto(precio);
    }
}
