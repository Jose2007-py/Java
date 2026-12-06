package Semana_6.Vehiculo;

public class Vehiculo {
    private String marca;
    private String modelo;
    private int velocidad;

    private void validarMarca(String marca) {
        if(marca==null||marca.isBlank()) {
            throw new IllegalArgumentException("La marca no puede estar vacia");
        }
    }
    private void validarModelo(String modelo) {
        if(modelo==null||modelo.isBlank()) {
            throw new IllegalArgumentException("La modelo no puede estar vacio");
        }
    }

    public String getMarca() {
        return marca;
    }
    public String getModelo() {
        return modelo;
    }
    public int getVelocidad() {
        return velocidad;
    }
    public void setMarca(String marca) {
        validarMarca(marca);
        this.marca = marca;
    }
    public void setModelo(String modelo) {
        validarModelo(modelo);
        this.modelo = modelo;
    }

    Vehiculo(String marca, String modelo) {
        setMarca(marca);
        setModelo(modelo);
        this.velocidad = 0;
    }
    public Vehiculo(String marca) { this(marca, "Estándar"); // Reutiliza el constructor principal
       }

    public void acelerar(int incremento) {
        if(incremento<=0) {
            throw new IllegalArgumentException("el incremento no puede ser menor que 0");
        }else{
            this.velocidad += incremento;

        }
    }
    public void mostrarInformacion() {
        System.out.println("Marca: " + getMarca());
        System.out.println("Modelo: " + getModelo());
        System.out.println("Velocidad: " + getVelocidad());
    }
}
