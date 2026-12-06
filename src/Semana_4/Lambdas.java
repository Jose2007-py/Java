package Semana_4;

import java.util.ArrayList;
import java.util.function.BiFunction;

public class Lambdas {

    static void main(String[] args) {
         ArrayList<String> nombres = new ArrayList<>();

         nombres.add("Juan");
         nombres.add("Laura");
         nombres.add("Carlos");
         nombres.forEach(nombre-> {
             if (nombre.length() >4) {
                 System.out.println(nombre);
             }
         });

         ArrayList<Integer> numeros = new ArrayList<>();

         numeros.add(3);
         numeros.add(8);
         numeros.add(12);
         numeros.add(5);
         numeros.forEach(numero -> System.out.println(numero*2));
         System.out.println("///////////////////////");

     }
}
