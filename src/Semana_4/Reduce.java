package Semana_4;

import java.util.ArrayList;

public class Reduce {
    public static void main(String[] args) {
       ArrayList<Integer> numeros = new ArrayList<>();
        numeros.add(10);
        numeros.add(20);
        numeros.add(30);
        numeros.add(40);
        int suma=numeros.stream()
                .reduce(0, (acumulador,numero)->acumulador+numero);
       System.out.println(suma);


    }
}
