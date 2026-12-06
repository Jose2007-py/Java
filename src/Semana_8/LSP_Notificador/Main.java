package Semana_8.LSP_Notificador;

public class Main {
    public static void main(String[] args) {
        CanalNotificacion canal=new NotificadorConsola();
        CanalNotificacion canal2=new NotificadorCorreo("juan2007acosta@gmail.com");
        AlertaSistema sistema=new AlertaSistema(canal2);
        sistema.notificar("Hola");
    }
}
