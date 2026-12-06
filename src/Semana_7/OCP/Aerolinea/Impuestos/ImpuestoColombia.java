package Semana_7.OCP.Aerolinea.Impuestos;

public class ImpuestoColombia implements Impuesto{
    @Override
    public double aplicar(double tarifa) {
        return tarifa*1.19;
    }
}
