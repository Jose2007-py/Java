package Semana_7.Proyecto;

public class NotificacionSMS implements Notificacion {
    private final VisualizadorAlertas visualizadorAlertas = new VisualizadorAlertas();
    @Override
    public void enviarNotificacion(Alerta alerta) {
        System.out.println("Enviando notificacion por SMS...");
        visualizadorAlertas.mostrarDetalles(alerta);
    }
}
