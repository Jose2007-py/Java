package Semana_4;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class referencias_metodos {
    public static void main(String[] args) {
        //IGUAL
        //referencias a metdos -> metodos ya existentes
        //nombre -> nombre.toUpperCase()
        //String::toUpperCase

        ArrayList<String> nombres=new ArrayList<>();
        nombres.add("Juan");
        nombres.add("Marco");

        nombres.forEach(System.out::println);
        ArrayList<Integer> numeros = new ArrayList<>();
        numeros.add(2);
        numeros.add(5);
        numeros.add(8);
        numeros.add(10);
        numeros.add(3);

        List<Integer> numeros2=numeros.stream().filter(numero -> numero >4)
                .map(numero -> numero *2).collect(Collectors.toList());
        System.out.println(numeros2);

    }
}
