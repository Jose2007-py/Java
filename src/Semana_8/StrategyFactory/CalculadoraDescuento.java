package Semana_8.StrategyFactory;

public class CalculadoraDescuento {
    private Descuento descuento;
    public CalculadoraDescuento(Descuento descuento) {
        this.descuento = descuento;
    }

    public void setDescuento(Descuento descuento) {
        this.descuento = descuento;
    }
    public double calcular(double precio){
      return descuento.aplicar(precio);
    }
}
