package Semana_7.OCP.Aerolinea;

public abstract class Transporte implements Tarifas {
    protected double tarifaBase;
    protected double distancia;

    public Transporte(double tarifaBase, double distancia) {
        this.tarifaBase = tarifaBase;
        this.distancia = distancia;

    }


    public void mostrarTarifa(){
        System.out.println("Tarifa Base: " + calcularTarifa() );
    }
}
