package Semana_6.Vehiculo;

public class Carro extends Vehiculo {
    private int numeroPuertas;
    public Carro(String marca, String modelo, int numeroPuertas) {
        super(marca, modelo);
        setNumeroPuertas(numeroPuertas);
    }
    Carro(String marca, int numeroPuertas) {
        super(marca); // 1. Llama al constructor de Vehiculo(marca)
        setNumeroPuertas(numeroPuertas); // 2. Valida y asigna el atributo propio del Carro
    }
    private void validarNumeroPuertas(int numeroPuertas) {
        if (numeroPuertas <= 0) {
            throw new IllegalArgumentException("El numero de puertas tiene que ser mayor a 0");
        }
    }
    public void setNumeroPuertas(int numeroPuertas) {
        validarNumeroPuertas(numeroPuertas);
        this.numeroPuertas = numeroPuertas;
    }
    public int getNumeroPuertas() {
        return numeroPuertas;
    }


    public static class Main {
        public static void main(String[] args) {
            Carro carro1=new Carro("Toyota","2025", 4);
            Motocicleta moto1=new Motocicleta("Kawasaki","2025", 150);
            carro1.acelerar(100);
            moto1.acelerar(120);
            carro1.mostrarInformacion();
            System.out.println();
            moto1.mostrarInformacion();
        }
    }
}
