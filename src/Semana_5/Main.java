package Semana_5;

public class Main {
    public static void main(String[] args) {

        Libro libro1=new Libro("Cien años de soledad ","Gabriel García Márquez","978-84-376-0494-7");
        libro1.mostrarInformacion();
        libro1.prestar();
        libro1.mostrarInformacion();
        libro1.devolver();
        try{
            Libro libro2=new Libro("El principito","Antoine de Saint-Exupéry"," ");
        }catch (Exception e){
            System.out.println(e.getMessage());
        }

        }
}

