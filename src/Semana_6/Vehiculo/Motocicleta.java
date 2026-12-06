package Semana_6.Vehiculo;

public class Motocicleta extends Vehiculo {
    private int cilindrada;

    public Motocicleta(String marca, String modelo, int cilindrada) {
        super(marca, modelo);
        setCilindrada(cilindrada);
    }
    private void validarCilindrada(int cilindrada) {
        if (cilindrada <=0) {
            throw new IllegalArgumentException("El cilindraje tiene que ser mayor a 0");
        }
    }
    public void setCilindrada(int cilindrada) {
        validarCilindrada(cilindrada);
        this.cilindrada = cilindrada;
    }


    public int getCilindrada() {
        return cilindrada;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Cilindrada: " + getCilindrada());
    }
}
