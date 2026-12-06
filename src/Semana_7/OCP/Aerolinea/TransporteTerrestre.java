package Semana_7.OCP.Aerolinea;

public class TransporteTerrestre extends Transporte  {

    public TransporteTerrestre(double tarifaBase, double distancia) {
        super(tarifaBase, distancia);
    }

    @Override
    public double calcularTarifa() {
        return tarifaBase + distancia;
    }
}
