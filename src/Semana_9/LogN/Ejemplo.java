package Semana_9.LogN;

public class Ejemplo {
    public static int busquedaBinaria(int[] ordenado, int objetivo){
        int izquierda=0;
        int derecha =ordenado.length-1;
        while(izquierda<= derecha){
            int medio = izquierda + (derecha - izquierda) / 2;
            if(ordenado[medio] == objetivo){
                return medio;
            }else if(ordenado[medio] < objetivo){
                izquierda = medio + 1;
            }else {
                derecha = medio - 1;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int[] datos = {1,2,3,4,5,6,7,8,9,10};
        System.out.println(busquedaBinaria(datos,10));
        IO.println(busquedaBinaria(datos,11));
    }
}
