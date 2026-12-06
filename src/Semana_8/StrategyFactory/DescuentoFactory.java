package Semana_8.StrategyFactory;

public class DescuentoFactory {
    public static Descuento crearDescuento(String tipo){
        switch (tipo.toUpperCase()){
            case "SIN_DESCUENTO":
                return new SinDescuento();
            case "TRAVEL_SALE":
                return new TravelSale();
            case "BLACK_FRIDAY":
                return new BlackFriday();
            default:
                throw new IllegalArgumentException("No se encontro el descuento");
        }
    }
}
