package Semana_8.DIP.REFACT;

public class ArchivoLogger implements Logger{
    private String archivo;
    public ArchivoLogger(String archivo) {
        this.archivo = archivo;
    }
    @Override
    public void registrar(String usuario) {
        System.out.println("Inicio de sesion de "+usuario+" guardado en: "+this.archivo);
    }
}
