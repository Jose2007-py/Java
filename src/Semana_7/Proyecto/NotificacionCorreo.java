package Semana_7.Proyecto;

public class NotificacionCorreo implements Notificacion {
    private final VisualizadorAlertas visualizadorAlertas = new VisualizadorAlertas();
    @Override
    public void enviarNotificacion(Alerta alerta) {
        System.out.println("Enviando notificacion por correo...");
        visualizadorAlertas.mostrarDetalles(alerta);
    }
}
