package Semana_7.OCP.Aerolinea;

public class TransporteMaritimo extends Transporte{
     private double costoAdicional;
    public TransporteMaritimo(double tarifaBase, double distancia, double costoAdicional) {
      super(tarifaBase, distancia);
      this.costoAdicional = costoAdicional;
    }

    @Override
    public double calcularTarifa() {
        return tarifaBase + distancia + costoAdicional;
    }
}
