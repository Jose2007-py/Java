package Semana_7.Proyecto;

import java.util.ArrayList;
import java.util.List;

public class GestorAlertas {
    private final List<Notificacion> canales=new ArrayList<>();
    public GestorAlertas(List<Notificacion> canales) {
      validarListaCanales(canales);

    }



    private void validarListaCanales(List<Notificacion> canales){
        if(canales==null||canales.size()==0){
            throw new IllegalArgumentException("La lista de canales no puede ser vacia");
        }
        this.canales.addAll(canales);
    }
    public void agregarCanal(Notificacion canal){
        if(canal==null){
            throw new IllegalArgumentException("El canal no puede ser vacia");
        }
        canales.add(canal);
    }
    public void procesarSituacion(SituacionMonitoreo situacionMonitoreo){
        if(situacionMonitoreo==null){
            throw new IllegalArgumentException("La situacion no puede ser vacia");
        }
        if(situacionMonitoreo.detectarAnomalia()){
            Alerta alerta=situacionMonitoreo.generarAlerta();
            canales.forEach(canal->{
                canal.enviarNotificacion(alerta);
            });
        }
    }
}
