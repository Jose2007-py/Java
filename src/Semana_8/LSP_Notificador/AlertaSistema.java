package Semana_8.LSP_Notificador;

public class AlertaSistema {
    private CanalNotificacion canal;
    public AlertaSistema(CanalNotificacion canal) {
        this.canal = canal;
    }
    public void notificar(String mensaje) {
        canal.enviar(mensaje);
    }
}
