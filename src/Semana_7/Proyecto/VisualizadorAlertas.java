package Semana_7.Proyecto;



public class VisualizadorAlertas {
    public void mostrarResumen(Alerta alerta){
        if (alerta == null) throw new IllegalArgumentException("La alerta no puede ser nula");
        System.out.printf("[%s]%n%s%n",alerta.getSeveridad(),alerta.getMensaje());
    }
    public void mostrarDetalles(Alerta alerta){
        if (alerta == null) throw new IllegalArgumentException("La alerta no puede ser nula");
        System.out.printf("%s%n[%s]%n%s ",alerta.getIdentificador(),alerta.getSeveridad(),alerta.getMensaje());
        System.out.printf("%nFecha:%1$td/%1$tm/%1$tY | Hora: %1$tH:%1$tM%n", alerta.getFecha());

    }
}
