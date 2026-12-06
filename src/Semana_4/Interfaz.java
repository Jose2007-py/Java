package Semana_4;

import java.util.function.BiFunction;

public class Interfaz {
    public static void main(String[] args) {
        BiFunction<Integer, Integer, Integer> multiplicar = (a, b) -> a * b;
        System.out.println(multiplicar.apply(5, 6));

        @FunctionalInterface
        interface Calculadora {
            int calcular(int a, int b);
        }
        Calculadora mayor= (a, b) -> {
    if(a>b){
        return a;
            }else{
                return b;
            }
        };
        System.out.println(mayor.calcular(17, 9));

    }
}
