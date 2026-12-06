package Semana_8.LSP;

public class SmartTV extends Dispositivo implements ConectableWifi {

    @Override
    public void conectarWifi(String red) {
        System.out.println("Dispositivo conectado a: "+red);
    }

}
