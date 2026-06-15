package org.example.model;

public class Persona {
    protected String nombre;
    protected String apellido;
    protected String rut;
    protected int edad;

    public Persona(String nombre, String apellido, String rut, int edad) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.rut = rut;
        this.edad = edad;
    }

    public Persona(String nombre) {
    }

    public String getRut() {
        return rut;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public int getEdad() {
        if (edad >= 0){
            return edad;
        }
        System.out.println("La edad esta negativo");
        return 0;


    }

    public void setEdad(int edad) {
        if (edad >= 0) {
            this.edad = edad;
        }
        System.out.println("La edad esta negativo");

    }

}
