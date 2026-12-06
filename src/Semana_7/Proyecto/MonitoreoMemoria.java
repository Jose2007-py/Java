package Semana_7.Proyecto;


public class MonitoreoMemoria implements SituacionMonitoreo {
    private int porcentajeUsado;
    private int porcentajeMaximo;
    public MonitoreoMemoria(int porcentajeUsado) {
        validarPorcentajeUsado(porcentajeUsado);
        this.porcentajeMaximo=98;
    }

    private void validarPorcentajeUsado(int porcentajeUsado){
        if (porcentajeUsado<0||porcentajeUsado>100){
            throw new IllegalArgumentException("Incoherente porcentaje usado no valido");
        }
        this.porcentajeUsado = porcentajeUsado;
    }

    @Override
    public boolean detectarAnomalia() {
        return porcentajeUsado>porcentajeMaximo;
    }

    @Override
    public Alerta generarAlerta() {
        if (detectarAnomalia()){
            return new Alerta("MEM-001","Sobrecarga de la memoria: "+porcentajeUsado+"%", NivelSeveridad.ALTO);
        }
        return null;
    }
}
