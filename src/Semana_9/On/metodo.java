package Semana_9.On;

import java.util.HashSet;

public class metodo {
    public static int contarMayoresQue(int[] numeros, int limite){
        int contador = 0;
        for(int i=0; i<=numeros.length-1; i++){
            if(numeros[i]>limite){
                contador++;
            }
        }
        return contador;

    }

    public static boolean tieneDuplicadosRapido(int[] datos){
        HashSet<Integer> duplicados = new HashSet<>();
        for(int i=0; i<=datos.length-1; i++){
            if(!duplicados.add(datos[i])){
                return true;
            }
        }
        return false;
    }
    static void main() {

        int[] numeros = new int[] {1,2,3,4,5,6,7,8,9,5};
        System.out.println(tieneDuplicadosRapido(numeros));
    }
}
