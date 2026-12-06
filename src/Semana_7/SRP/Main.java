package Semana_7.SRP;

public class Main {
    public static void main(String[] args) {
        CalculadorMulta multa = new CalculadorMulta();
        RepositorioPrestamo repositorio = new RepositorioPrestamo();

        GeneradorComprobante generador = new GeneradorComprobante();
        RegistradorPrestamo registrador = new RegistradorPrestamo();
        SistemaDeBiblioteca sistema=new SistemaDeBiblioteca(multa,repositorio, registrador, generador);

        sistema.procesarPrestamo("Juan","Harry Potter");
        sistema.procesarMulta("Juan","Harry Potter",3);

    }
}
