package Semana_8.DIP.REFACT;

public class Main {
    public static void main(String[] args) {
        Logger Archivo=new ArchivoLogger("ejemplo.txt");
        Logger Consola=new ConsolaLogger();
        SistemaAutenticacion sistema=new SistemaAutenticacion(Archivo);
        sistema.verificar("pedro");
    }
}
