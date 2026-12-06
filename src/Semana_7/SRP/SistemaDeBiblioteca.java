package Semana_7.SRP;
public class SistemaDeBiblioteca {

    private CalculadorMulta calculador;
    private GeneradorComprobante generador;
    private RegistradorPrestamo registrador;
    private RepositorioPrestamo repositorio;

    public SistemaDeBiblioteca(CalculadorMulta calculador, RepositorioPrestamo repositorio, RegistradorPrestamo registrador, GeneradorComprobante generador) {
        this.calculador = calculador;
        this.repositorio = repositorio;
        this.registrador = registrador;
        this.generador = generador;
    }
    public void procesarPrestamo(String nombreUsuario, String nombreLibro) {
        registrador.registrarPrestamo(nombreUsuario,nombreLibro);
        repositorio.guardarPrestamo(nombreUsuario,nombreLibro);
    }
    public void procesarMulta(String nombreUsuario, String nombreLibro, int diasRetraso) {
        double multa=calculador.calcularMulta(diasRetraso);
        generador.generarComprobante(nombreUsuario,nombreLibro,multa);

    }
}
