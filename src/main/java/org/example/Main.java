package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Persona persona1 = new Persona();
        persona1.nombre = "Juan Gomez";
        persona1.edad = 30;
        persona1.tel = 1533332566;
        persona1.direccion = "Jujuy 1500";
        persona1.puedeVolar = true;
        persona1.puedeSaltar = true;
        persona1.puedeMagia = false;
        persona1.mostrarDatosPersonales();
        persona1.mostrarTodasLasHabilidades();
    }
}