package Semana_6.Figuras;

public class Circulo extends Figura{
    private double radio;

    Circulo(double radio) {
        setRadio(radio);
    }
    private void validarRadio(double radio) {
        if (radio<=0){
            throw new  IllegalArgumentException("El radio tiene que ser mayor a 0");
        }
        this.radio = radio;
    }
    public void setRadio(double radio) {
     validarRadio(radio);

    }
    public double getRadio() {
        return radio;
    }

    @Override
    public double calcularArea() {
        return Math.PI*Math.pow(radio,2);
    }

}
