package org.example;

public class Persona {
    public String nombre;
    public int edad;
    public int tel;
    public String direccion;
    public boolean puedeSaltar;
    public boolean puedeVolar;
    public boolean puedeMagia;

    public void mostrarDatosPersonales(){
        System.out.println("nombre: " + nombre);
        System.out.println("edad: " + edad);
        System.out.println("telefono: " + tel);
        System.out.println("direccion: " + direccion);
    }

    public void saltar(){
        if (puedeSaltar) {
            System.out.println("puede saltar");
        } else {
            System.out.println("no puede saltar");
        }
    }

    public void volar(){
        if (puedeVolar) {
            System.out.println("puede volar");
        } else {
            System.out.println("no puede volar");
        }
    }

    public void magia() {
        if (puedeMagia) {
            System.out.println("puede hacer magia");
        } else {
            System.out.println("no puede hacer magia");
        }
    }

    public void mostrarTodasLasHabilidades(){
        volar();
        saltar();
        magia();
    }
}
