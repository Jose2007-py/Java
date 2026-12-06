package Semana_6.Figuras;

public class Triangulo extends Figura{
    private double base;
    private double altura;
    public Triangulo(double base, double altura){
        setBase(base);
        setAltura(altura);
    }

    private void validarBase(double base){
        if(base<=0){
         throw  new IllegalArgumentException("Base no puede ser negativa");
        }
        this.base = base;
    }
    private void validarAltura(double altura){
        if(altura<=0){
            throw new IllegalArgumentException("Altura no puede ser negativa");
        }
        this.altura = altura;
    }
    public double getBase(){
        return this.base;
    }

    public void setBase(double base) {
     validarBase(base);
    }
    public double getAltura(){
        return this.altura;
    }
    public void setAltura(double altura) {
        validarAltura(altura);
    }


    @Override
    public double calcularArea() {
        return (base*altura)/2;
    }
}
