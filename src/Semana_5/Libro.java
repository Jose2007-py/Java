package Semana_5;

public class Libro {
    private String titulo;
    private String autor;
    private String isbn;
    private boolean disponible;
    private void validarTitulo(String titulo){
        if(titulo==null || titulo.isBlank()){
            throw new IllegalArgumentException("El título no puede estar vacío");
        }
    }
    private void validarAutor(String autor){
        if(autor==null || autor.isBlank()){
            throw new IllegalArgumentException("El autor no puede ser vacio");
        }
    }
    private void validarISBN(String isbn){
        if(isbn==null || isbn.isBlank()){
            throw new IllegalArgumentException("El codigo ISBN no puede ser vacio");
        }
    }


    public String getTitulo() {
        return titulo;
    }
    public void setTitulo(String titulo) {
        validarTitulo(titulo);
        this.titulo = titulo;
    }
    public String getAutor() {
        return autor;
    }
    public void setAutor(String autor) {
        validarAutor(autor);
        this.autor = autor;
    }
    public String getISBN() {
        return isbn;
    }
    public void setISBN(String isbn) {
        validarISBN(isbn);
        this.isbn = isbn;
    }
    public boolean isDisponible() {
        return disponible;
    }



    Libro(String tituloInicial, String autorInicial, String isbnInicial) {
        setTitulo(tituloInicial);
        setAutor(autorInicial);
        setISBN(isbnInicial);
        this.disponible = true;


    }
    public void prestar(){
        if(!disponible){
            System.out.println("El libro ya esta prestado");

        }else{
            System.out.println("Prestado con exito");
            this.disponible = false;
        }
    }
    public void devolver(){
        if(disponible){
            System.out.println("El libro no esta prestado");
        }else{
            System.out.println("Devuelto con exito");
            this.disponible = true;
        }
    }


    void mostrarInformacion(){
        System.out.println("Titulo: " + getTitulo());
        System.out.println("Autor: " + getAutor());
        System.out.println("ISBN: " + getISBN());
        if(disponible){
            System.out.println("Disponible");
        }else{
            System.out.println("No Disponible");
        }
    }
}
