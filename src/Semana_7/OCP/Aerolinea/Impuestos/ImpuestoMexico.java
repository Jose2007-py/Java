package Semana_7.OCP.Aerolinea.Impuestos;

public class ImpuestoMexico implements Impuesto {
    @Override
    public double aplicar(double tarifa) {
        return tarifa*1.16;
    }
}
