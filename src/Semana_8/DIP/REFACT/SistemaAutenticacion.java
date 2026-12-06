package Semana_8.DIP.REFACT;

public class SistemaAutenticacion {
    private Logger logger;
    public SistemaAutenticacion(Logger logger) {
        this.logger = logger;
    }
    public void verificar(String usuario) {
        logger.registrar(usuario);
    }
}
