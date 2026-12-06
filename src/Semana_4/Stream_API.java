package Semana_4;

import java.util.ArrayList;

public class Stream_API {
    public static void main(String[] args) {
//        Tenemos una lista
//        ArrayList<Integer> numeros = new ArrayList<>();
//
//        numeros.add(4);
//        numeros.add(11);
//        numeros.add(7);
//        numeros.add(20);
//        numeros.add(3);
        //Strema con filter
//        numeros.stream().filter(n -> n > 10).forEach(n -> System.out.println(n));

        ArrayList<Integer> edades = new ArrayList<>();

        edades.add(15);
        edades.add(22);
        edades.add(17);
        edades.add(30);
        edades.add(19);
        edades.stream().filter(edad -> edad>=18).forEach(edad -> System.out.println(edad));

        ArrayList<String> nombres = new ArrayList<>();

        nombres.add("Juan");
        nombres.add("Alejandro");
        nombres.add("Sofía");
        nombres.add("Andrés");
        nombres.add("Leo");
        nombres.stream().filter(nombre -> nombre.length()>4).forEach(nombre -> System.out.println(nombre));

        ArrayList<Integer> numeros = new ArrayList<>();

        numeros.add(3);
        numeros.add(8);
        numeros.add(12);
        numeros.add(5);
        numeros.add(20);
        numeros.add(7);

        numeros.stream().filter(numero -> numero%2==0 && numero>6)
                .forEach(numero -> System.out.println(numero));
    }
}
