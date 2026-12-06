package Semana_8.DIP.REFACT;

public class ConsolaLogger implements Logger {
    @Override
    public void registrar(String usuario) {
        System.out.print(usuario+" ha iniciado sesion correctamente");
    }
}
