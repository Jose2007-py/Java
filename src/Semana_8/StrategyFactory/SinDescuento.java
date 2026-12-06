package Semana_8.StrategyFactory;

public class SinDescuento implements Descuento{
    @Override
    public double aplicar(double precio) {
        return precio;
    }
}
