package Semana_6.Figuras;

public abstract class Figura {
   public abstract double calcularArea();
    public void mostrarArea() {
        System.out.println("Area: "+calcularArea());
    };
}
