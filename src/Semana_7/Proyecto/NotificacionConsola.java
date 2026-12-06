package Semana_7.Proyecto;

public class NotificacionConsola implements Notificacion {
    private final VisualizadorAlertas visualizadorAlertas = new VisualizadorAlertas();
    @Override
    public void enviarNotificacion(Alerta alerta) {
        System.out.println("Enviando notificacion por consola...");
        visualizadorAlertas.mostrarDetalles(alerta);
    }
}
