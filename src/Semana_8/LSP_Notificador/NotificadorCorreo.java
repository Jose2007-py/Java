package Semana_8.LSP_Notificador;

public class NotificadorCorreo implements CanalNotificacion {
    private String correoDestino;
    public NotificadorCorreo(String correoDestino) {
        this.correoDestino = correoDestino;
    }

    @Override
    public void enviar(String mensaje) {
        System.out.println("Correo: " + mensaje+"\n"+"Destino: " + this.correoDestino);
    }

}
