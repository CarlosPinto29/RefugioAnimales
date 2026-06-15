package org.example.model;

import java.util.ArrayList;
import java.util.List;

public class Cliente extends Persona {
    private List<Mascota> mascotas = new ArrayList<>();

    private String email;
    private String telefono;
    private String direccion;

    public Cliente(String nombre, String apellido, String rut, int edad, String email, String telefono, String direccion) {
        super(nombre,  apellido, rut, edad);
        this.email = email;
        this.telefono = telefono;
        this.direccion = direccion;
    }
    public void agregarMascota(Mascota mascota) {
        this.mascotas.add(mascota);

    }


    public void eliminarMascota(Mascota mascota) {
        this.mascotas.remove(mascota);
    }

    public List<Mascota> getMascotas() {
        return mascotas;
    }

    public void setMascotas(List<Mascota> mascotas) {
        this.mascotas = mascotas;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }
}
