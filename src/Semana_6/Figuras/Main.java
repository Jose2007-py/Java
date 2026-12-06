package Semana_6.Figuras;

import java.util.ArrayList;

public class Main {
    public static void mostrarAreaFigura(Figura figura){
      figura.mostrarArea();
    }
    public static void main(String[] args) {
        ArrayList<Figura> figuras = new ArrayList<>();
        figuras.add(new Circulo(3.19));
        figuras.add(new Cuadrado(5));
        figuras.add(new Triangulo(6,7));

        figuras.stream().forEach(figura -> {mostrarAreaFigura(figura);
        });

    }

}
