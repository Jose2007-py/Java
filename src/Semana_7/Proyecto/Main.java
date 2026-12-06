package Semana_7.Proyecto;


import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
    List<Notificacion>canales=new ArrayList<>();
    List<SituacionMonitoreo>situaciones=new ArrayList<>();
    Notificacion sms=new NotificacionSMS();
    Notificacion correo=new NotificacionCorreo();
    Notificacion consola=new NotificacionConsola();
    SituacionMonitoreo cpu1=new MonitoreoCPU(98);
    SituacionMonitoreo cpu2=new MonitoreoCPU(50);
    SituacionMonitoreo mem1=new MonitoreoMemoria(100);
    canales.add(correo);
    canales.add(consola);
    canales.add(sms);
    situaciones.add(cpu1);
    situaciones.add(cpu2);
    situaciones.add(mem1);
    GestorAlertas gestorAlertas=new GestorAlertas(canales);

for (SituacionMonitoreo situacion : situaciones) {
    gestorAlertas.procesarSituacion(situacion);

}




    }
}
