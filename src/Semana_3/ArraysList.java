package Semana_3;

import java.util.ArrayList;
public class ArraysList {
    static void main() {
        ArrayList<Integer> numeros = new ArrayList<>();
        int[]a=new int[10];
        for(int i=0;i<a.length;i++){}
        numeros.add(4);
        numeros.add(4);
        numeros.add(5);
        numeros.add(7);
        numeros.add(2);
        numeros.add(9);
        numeros.add(4);


//        for (int i = 0; i < numeros.size(); i++) {
//            boolean esRepetido = false;
//            for (int j = 0; j < i; j++) {
//                if (numeros.get(i).equals(numeros.get(j))) {
//                    esRepetido = true;
//                    break;
//                }
//            }
//            if (esRepetido == true) {
//                numeros.remove(i);
//                i--;
//            }
//        }
        for (int i = 0; i < numeros.size(); i++) {
            System.out.print(numeros.get(i)+" ");
        }


    }
}
