package Semana_7.OCP.Aerolinea;

public class TransporteAereo extends Transporte{


    private double recargo;
    public TransporteAereo(double tarifaBase, double distancia, double recargo) {
       super(tarifaBase, distancia);
       this.recargo = recargo;
    }

    @Override
    public double calcularTarifa() {
        return tarifaBase + distancia + recargo;
    }
}
