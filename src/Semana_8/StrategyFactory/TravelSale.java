package Semana_8.StrategyFactory;

public class TravelSale implements Descuento {
    @Override
    public double aplicar(double precio) {
        return precio * 0.85;
    }
}
