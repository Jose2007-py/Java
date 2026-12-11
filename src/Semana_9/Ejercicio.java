package Semana_9;

public class Ejercicio {
    public static void busquedaLinealConConteo(int[] datos, int objetivo){
        int contador = 0;
        int indice = -1;
        for(int i = 0; i < datos.length; i++){
            contador++;

            if(datos[i] == objetivo){
                indice = i;
                break;
            }


        }
        System.out.println("Numero encontrado en la posicion: " + indice);
        System.out.println("Comparaciones hechas: " + contador);
    }
    public static void busquedaBinariaConConteo(int[] datos, int objetivo){
        int contador = 0;
        int indice = -1;
        int izquierda = 0;
        int derecha = datos.length - 1;
        while (izquierda <= derecha){

            int medio = izquierda + (derecha - izquierda) / 2;
            contador++;

            if(datos[medio] == objetivo){
                indice = medio;
                break;

            }else if(datos[medio] < objetivo){
                izquierda = medio + 1;

            }else {
                derecha = medio - 1;

            }
        }
        System.out.println("Numero encontrado en la posicion: " + indice);
        System.out.println("Comparaciones hechas: " + contador);

    }
    public static void main(String[] args) {
        int[] datos = new int[100000];
        for(int i = 0; i < datos.length; i++){
            datos[i] = i+1;
        }
        busquedaBinariaConConteo(datos, 99999);
        busquedaLinealConConteo(datos, 99999);
        busquedaBinariaConConteo(datos, 150000);
        busquedaLinealConConteo(datos, 150000);

    }
}
