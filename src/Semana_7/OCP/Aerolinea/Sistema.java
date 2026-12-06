package Semana_7.OCP.Aerolinea;

import Semana_7.OCP.Aerolinea.Impuestos.Impuesto;

public class Sistema {
    public double calculador(Tarifas tarifas, Impuesto impuesto){
        return impuesto.aplicar(tarifas.calcularTarifa());
    }
}
