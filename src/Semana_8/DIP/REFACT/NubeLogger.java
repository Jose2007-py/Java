package Semana_8.DIP.REFACT;

public class NubeLogger implements Logger{
    private String urlServidor;
   public NubeLogger(String urlServidor) {
       this.urlServidor = urlServidor;
   }
    @Override
    public void registrar(String usario) {
        System.out.println("Inicio de sesion exitoso en: "+this.urlServidor);
    }
}
