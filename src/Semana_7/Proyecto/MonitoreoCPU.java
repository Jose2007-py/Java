package Semana_7.Proyecto;

public class MonitoreoCPU implements SituacionMonitoreo {

    private double temperaturaActual;
    private double temperaturaMaxima;

    public MonitoreoCPU(double temperaturaActual) {
    validarTemperaturaActual(temperaturaActual);
    this.temperaturaMaxima = 95;
    }
    private void validarTemperaturaActual(double temperaturaActual){
        if (temperaturaActual<0){
            throw new IllegalArgumentException("Temperatura no puede ser negativo");
        }
        this.temperaturaActual = temperaturaActual;
    }



    @Override
    public boolean detectarAnomalia() {
       return temperaturaActual >= temperaturaMaxima;
    }

    @Override
    public Alerta generarAlerta() {
        if (detectarAnomalia()){
        return new Alerta("C001","Temperatura crítica de CPU: "+temperaturaActual+"°C", NivelSeveridad.CRITICO);

        }
        return null;

    }

}
