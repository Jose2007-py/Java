package Semana_6.Figuras;

public class Cuadrado extends Figura{
    private double lado;
    public Cuadrado(double lado) {
        setLado(lado);
    }
    private  void validarLado(double lado) {
        if(lado<0){
            throw new IllegalArgumentException("Lado no puede ser negativo");
        }
        this.lado = lado;
    }
    public void setLado(double lado) {
        validarLado(lado);
    }
    public double getLado() {
        return this.lado;
    }

    @Override
    public double calcularArea() {
        return lado*lado;
    }
}
