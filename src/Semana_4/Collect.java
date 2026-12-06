package Semana_4;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Collect {
    public static void main(String[] args) {
//        ArrayList<Integer> numeros = new ArrayList<>();
//        numeros.add(2);
//        numeros.add(5);
//        numeros.add(8);
//        numeros.add(10);
//        List<Integer> filtrados = numeros.stream()
//                .filter(numero -> numero > 5)
//                .collect(Collectors.toList());

        ArrayList<String> nombres = new ArrayList<>();
        nombres.add("Ana");
        nombres.add("Alejandro");
        nombres.add("Luis");
        nombres.add("Andrés");
        nombres.add("Sofía");

        List<String> nombresLargos= nombres.stream().filter(nombre-> nombre.length()>4)
                .collect(Collectors.toList());

        nombresLargos.forEach(nombresL -> System.out.println(nombresL));


    }
}
