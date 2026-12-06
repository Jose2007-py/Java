package Semana_4;

import java.util.ArrayList;

public class map {
    public static void main(String args[]) {
        ArrayList<Integer> numeros = new ArrayList<>();
        numeros.add(2);
        numeros.add(4);
        numeros.add(6);
        numeros.stream()
                .map(numero -> numero * 2)
                .forEach(numero -> System.out.println(numero));

        System.out.println("/////////////");
        //ArrayList<Integer> precios = new ArrayList<>();
//        precios.add(100);
//        precios.add(250);
//        precios.add(400);
//        precios.add(150);
//        precios.stream().map(precio -> precio-20)
//                .forEach(precio -> System.out.println(precio));
        System.out.println("///////////");
        ArrayList<Integer> precios = new ArrayList<>();

        precios.add(100);
        precios.add(250);
        precios.add(400);
        precios.add(150);
        precios.add(500);
        precios.stream().filter(precio -> precio>=250)
                .map(precio-> precio-20)
                .forEach(precio-> System.out.println(precio));

        ArrayList<Double> notas = new ArrayList<>();

        notas.add(2.5);
        notas.add(3.0);
        notas.add(4.2);
        notas.add(1.8);
        notas.add(4.8);

        notas.stream().filter(nota -> nota>=3.0)
                .map(nota -> nota+0.2)
                .forEach(nota -> System.out.println(nota));
    }
}
