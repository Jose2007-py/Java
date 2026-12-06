package Semana_3;

//Clase para excpecion propia
class EdadInvalidaException extends Exception {
    public EdadInvalidaException(String mensaje) {
        super(mensaje);
    }
}
public class Excepciones {
    public static void convertirNumero(String texto) {

        try {
            int numero = Integer.parseInt(texto);
            System.out.println(numero);


        } catch (NumberFormatException e) {
            System.out.println("Error: debes introducir un número entero válido");
        }
    }

    public static void dividir(String textoA, String textoB) {
        try {
            int numeroA = Integer.parseInt(textoA);
            int numeroB = Integer.parseInt(textoB);
            System.out.println(numeroA / numeroB);
        } catch (NumberFormatException e) {
            System.out.println("Introduce un numero valido");
        } catch (ArithmeticException e) {
            System.out.println("No se puede dividir entre cero");

        }
    }

    public static void dividirVarios(String[] a) {

        for (int i = 0; i < a.length; i += 2) {
            if (i + 1 >= a.length) {
                System.out.println("El arreglo tiene un número impar de elementos");
                break;
            }
            try {
                double division = 0;
                division = Integer.parseInt(a[i]) / Integer.parseInt(a[i + 1]);
                System.out.printf("Division: %.2f\n", division);
            } catch (NumberFormatException e) {
                System.out.println("Introduce un numero valido");
            } catch (ArithmeticException e) {
                System.out.println("No se puede dividir entre cero");
            }

        }
    }

    public static void operacion(int a) {
        try {
            System.out.println(100 / a);
        } finally {
            System.out.println("Operacion finalizada");
        }
    }

    public static void validarNota(double nota) {
        if (nota < 0 || nota > 5) {
            throw new IllegalArgumentException("La nota no puede ser entre 0 y 5");
        }
        System.out.println("Nota valida");
    }


    //excepcion propia

public static void main(String[] args) throws Exception {


    }
}

