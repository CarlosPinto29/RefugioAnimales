package org.example.model;

import org.example.interfaces.Adoptale;
import org.example.interfaces.Entrenable;

public class Perro extends Mascota implements Adoptale, Entrenable {

    public Perro(String nombre, int edad) {
        super(nombre, edad);
    }

    @Override
    public void hacerSonido() {
        System.out.println(nombre + " Dice: Guau! ");
    }

    @Override
    public String datosAdopcion() {
        return "Perro " + nombre + " Listo para adopción ";
    }

    @Override
    public void entrenar() {
        System.out.println(nombre + " Fue Entrenado! ");
    }

}
