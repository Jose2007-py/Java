package Semana_7.SRP;

public class GeneradorComprobante {

    public void generarComprobante(String nombreUsuario, String nombreLibro, double multa) {

        System.out.println("COMPROBANTE DE PRÉSTAMO");
        System.out.println("Usuario: " + nombreUsuario);
        System.out.println("Libro: " + nombreLibro);
        System.out.println("Multa: " + multa );
    }
}
