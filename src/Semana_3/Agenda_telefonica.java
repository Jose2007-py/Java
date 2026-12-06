package Semana_3;


import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Agenda_telefonica {
    public static void agregarContacto(String nombre, String telefono, HashMap<String, String> mapa) {
        if (nombre.isBlank() || telefono.isBlank()) {
            throw new IllegalArgumentException("El nombre y el teléfono son obligatorios");
        }else if (mapa.containsKey(nombre)) {
            System.out.println("El contacto ya existe");
        }else{
            mapa.put(nombre, telefono);
            System.out.println("Contacto agregado");
        }


    }

    public static void buscarContacto(String nombre, HashMap<String, String> mapa) {
        if (nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre es obligatorio para buscar");
        } else if (mapa.containsKey(nombre)) {
            System.out.println("Telefono de " + nombre + ": " + mapa.get(nombre));
        } else {
            System.out.println("Contacto no encontrado");
        }

    }

    public static void eliminarContacto(String nombre, HashMap<String, String> mapa) {
        if (nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre es obligatorio para eliminar");
        }else if (mapa.containsKey(nombre)) {
            mapa.remove(nombre);
            System.out.println("Contacto eliminado");
        } else {
            System.out.println("Contacto no encontrado");
        }
    }

    public static void main(String[] args) {
        int eleccion=0;
        boolean valido;
        Scanner sc = new Scanner(System.in);
        HashMap<String, String> contactos = new HashMap<>();

        while (eleccion != 4) {
            System.out.println("Que quieres hacer?");
            System.out.println("1. Agregar contacto");
            System.out.println("2. Buscar contacto");
            System.out.println("3. Eliminar contacto");
            System.out.println("4. Salir");
            valido = false;
            while(!valido) {
                try {
                    eleccion = sc.nextInt();
                    sc.nextLine();
                    valido = true;
                } catch (InputMismatchException e) {
                    System.out.println("Ingrese un numero");
                    sc.nextLine();
                }
            }

            String nombre ;
            String telefono;
            switch (eleccion) {

                case 1:
                    int agregar = 0;
                    valido = false;
                    while (!valido) {
                        try {
                            System.out.println("Cuantos contactos quiere agregar: ");
                            agregar = sc.nextInt();
                            sc.nextLine();
                            valido = true;

                        } catch (InputMismatchException e) {
                            System.out.println("Tipo incorrecto");
                            sc.nextLine();
                        }
                    }

                    while (agregar <= 0) {
                        System.out.println("Ingresa un dato valido: ");
                        agregar = sc.nextInt();
                        sc.nextLine();
                    }

                    for (int i = 1; i <= agregar; i++) {
                       valido = false;

                        while (!valido) {

                            System.out.println("Escribe el nombre del contacto " + i + " : ");
                            nombre = sc.nextLine().trim();
                            System.out.println("Escribe el telefono del contacto " + i + " : ");
                            telefono = sc.nextLine();
                            try {
                                agregarContacto(nombre, telefono, contactos);
                                valido = true;
                            } catch (IllegalArgumentException e) {
                                System.out.println(e.getMessage());
                            }
                        }
                    }
                    break;
                case 2:
                   valido = false;
                    while (!valido) {
                    System.out.println("Escribe el nombre del contacto que quieras buscar");
                    nombre = sc.nextLine().trim();
                    try {
                        buscarContacto(nombre, contactos);
                        valido = true;
                    } catch (IllegalArgumentException e) {
                            System.out.println(e.getMessage());
                        }
                    }
                    break;
                case 3:
                    valido=false;
                    while (!valido) {
                    System.out.println("Escribe el nombre del contacto que quieras eliminar");
                        nombre = sc.nextLine().trim();
                        try {
                            eliminarContacto(nombre, contactos);
                            valido = true;
                        }catch (IllegalArgumentException e){
                            System.out.println(e.getMessage());
                        }
                    }
                    break;
                case 4:
                    System.out.println("Saliendo..");
                    break;
                default:
                    System.out.println("Escribe una opcion valida");
                    break;

            }
        }
    }
}


