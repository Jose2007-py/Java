package Semana_8.StrategyFactory;

public class BlackFriday implements Descuento {
    @Override
    public double aplicar(double precio) {
        return precio * 0.75;
    }
}
