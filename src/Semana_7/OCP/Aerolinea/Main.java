package Semana_7.OCP.Aerolinea;

import Semana_7.OCP.Aerolinea.Impuestos.Impuesto;
import Semana_7.OCP.Aerolinea.Impuestos.ImpuestoColombia;
import Semana_7.OCP.Aerolinea.Impuestos.ImpuestoMexico;

public class Main {
    public static void main(String[] args) {
        Sistema sistema = new Sistema();
        Tarifas maritimo= new TransporteMaritimo(10000,200,100);
        Tarifas terrestre=new TransporteTerrestre(8000,300);
        Tarifas aereo = new TransporteAereo(12000,500,300);
        Impuesto colombia=new ImpuestoColombia();
        Impuesto mexico=new ImpuestoMexico();
        System.out.println( sistema.calculador(maritimo,colombia));
        System.out.println(sistema.calculador(terrestre,mexico));
        System.out.println( sistema.calculador(aereo,mexico));
    }
}
