package Semana_3;

import java.util.HashMap;

public class HashMaps {
    public static void mostrar(HashMap<String,Integer> map) {
        for (var datos: map.entrySet() ) {
            System.out.println( datos.getKey() + " - " + datos.getValue() );

        }
    }
    public static int contar(HashMap<String,Integer> map) {
        int contador = 0;
        for (var datos: map.entrySet() ) {
            if (datos.getValue()<5){
                contador++;
            }
        }
    return contador;
    }
    public static void buscar(String valor, HashMap<String,Integer> map) {
        boolean encontrado = false;
        Integer value=0;
        for (var datos: map.entrySet() ) {
            if (datos.getKey().equals(valor)) {
                encontrado = true;
                value=datos.getValue();
                break;
            }

        }
        if (encontrado){
            System.out.println("Cantidad de "+valor+" es "+value );
        }else  {
            System.out.println("No existe el valor de "+valor);
        }



    }
    public static void actualizar(String valor, Integer value,HashMap<String,Integer> map) {
        boolean encontrado = false;
        for (var datos: map.entrySet() ) {
            if (datos.getKey().equals(valor)) {
                encontrado = true;
                break;
            }

        }
        if (!encontrado) {
            System.out.println("No se encontro "+valor);
        }else if (value < 0) {
            System.out.println("El producto existe, pero la cantidad es negativa");
        }else{
            map.put(valor, value);
            System.out.println("Actualizado "+valor);
        }
    }
    static void main() {

        HashMap<String, Integer> inventario = new HashMap<>();

        inventario.put("Teclado", 8);
        inventario.put("Mouse", 3);
        inventario.put("Monitor", 2);
        inventario.put("Audifonos", 10);
        inventario.put("Camara", 4);

        mostrar(inventario);
        contar(inventario);
        buscar("Teclado", inventario);
        actualizar("Mouse", -5, inventario);


    }
}
    /*metodos importantes
        Agrega un par o actualiza una clave existente.
        put(clave, valor)
        Busca el valor asociado a una clave.
        get(clave)
        Comprueba si existe una clave.
        containsKey(clave)
        Elimina un par usando su clave.
        remove(clave)
        Devuelve la cantidad de pares.
        size()


        */

