package Semana_7.OCP.Impuestos;

public class Main {
    public static void main(String[] args) {
        Impuesto alimento = new ImpuestoAlimentos();
        Impuesto ropa = new ImpuestoRopa();
        CalculadoraImpuestos calculadora = new CalculadoraImpuestos();

        System.out.println(calculadora.calcularPrecio(alimento,100000));
        System.out.println(calculadora.calcularPrecio(ropa,100000));


    }
}
