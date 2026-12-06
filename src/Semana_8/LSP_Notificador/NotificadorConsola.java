package Semana_8.LSP_Notificador;

public class NotificadorConsola implements CanalNotificacion {
    @Override
    public void enviar(String mensaje) {
        System.out.println(mensaje);
    }

}
