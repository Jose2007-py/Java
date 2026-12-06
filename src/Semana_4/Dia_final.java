package Semana_4;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;


public class Dia_final {
    public static void main(String[] args) {
//        System.out.println("Depuracion");
//        List<Integer> numeros = Arrays.asList(
//                4, 7, 10, 13, 16, 19
//        );
//
//        List<Integer> resultado = numeros.stream()
//                .filter(numero -> numero % 2 == 1 && numero>10)
//                .map(numero -> numero *3)
//                .collect(Collectors.toList());
//
//        int suma = resultado.stream()
//                .reduce(0, Integer::sum);
//
//        System.out.println("Resultado: " + resultado);
//        System.out.println("Suma: " + suma);

        System.out.println("RETO INTEGRADOR DE VENTAS");
        List<Integer> ventas = Arrays.asList(
                150, 80, 300, 45, 220, 500, 90, 350, 120, 60
        );

        List<Integer> ventas2 = ventas.stream()
                .filter(venta -> venta >= 100)
                .collect(Collectors.toList());
        System.out.println(ventas2);
        List<Double> comisiones = ventas2.stream().map(comision -> comision * 0.05)
                .collect(Collectors.toList());
        System.out.println(comisiones);
        int suma = ventas2.stream().reduce(0, Integer::sum);
        System.out.println(suma);
        long contador = ventas2.stream().count();
        System.out.println(contador);

        System.out.println("NOTAS ACADEMICAS");
        List<Double> notas = Arrays.asList(
                2.5, 4.2, 3.8, 1.9, 4.7,
                3.0, 2.8, 4.0, 1.5, 3.6
        );
        List<Double> aprobadas = notas.stream().filter(nota -> nota >= 3.0)
                .collect(Collectors.toList());
        System.out.println(aprobadas);
        List<Double> notasAjustadas = aprobadas.stream()
                .map(ajustada -> Math.min(5, ajustada+1.0))
                .collect(Collectors.toList());
        System.out.println(notasAjustadas);
        double suma2=aprobadas.stream().reduce(0.0, Double::sum);
        System.out.println(suma2);
        long contador2 = aprobadas.stream().count();
        System.out.println(contador2);
        double promedio=suma2/contador2;
        System.out.println(promedio);
    }
}
