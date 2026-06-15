package org.example.service;

import org.example.interfaces.Entrenable;
import org.example.model.*;
import org.example.util.InputUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class RefugioService {
    private List<Cliente> clientes;
    private Scanner sc;

    public RefugioService() {
        clientes = new ArrayList<>();
        sc = new Scanner(System.in);
    }


    public void iniciar() {
        boolean salir = false;
        while (!salir) {
            System.out.println("\n=== REFUGIO ANIMAL ===");
            System.out.println("1) Crear cliente");
            System.out.println("2) Registrar mascota");
            System.out.println("3) Ver clientes y mascotas");
            System.out.println("4. Entrenar Mascotas");
            System.out.println("0) Salir");

            int opcion = InputUtil.leerInt();
            switch (opcion) {

                case 1:
                    crearCliente();
                    break;

                case 2:
                    registrarMascota();
                    break;

                case 3:
                    mostrarDatos();
                    break;

                case 4:
                    entrenarMascota();
                    break;

                case 0:
                    salir = true;
                    break;

                default:
                    System.out.println("Opción inválida");
            }
        }
    }

    private void crearCliente() {

        System.out.print("Nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Apellido: ");
        String apellido = sc.nextLine();

        System.out.print("RUT: ");
        String rut = sc.nextLine();

        System.out.print("Edad: ");
        int edad = InputUtil.leerInt();

        System.out.print("Email: ");
        String email = sc.nextLine();

        System.out.print("Teléfono: ");
        String telefono = sc.nextLine();

        System.out.print("Dirección: ");
        String direccion = sc.nextLine();

        Cliente cliente = new Cliente(
                nombre,
                apellido,
                rut,
                edad,
                email,
                telefono,
                direccion
        );


        clientes.add(cliente);

        System.out.println("Cliente registrado correctamente");
    }

    private void registrarMascota() {

        if (clientes.isEmpty()) {

            System.out.println("No existen clientes registrados");
            return;
        }

        System.out.println("\nClientes:");

        for (int i = 0; i < clientes.size(); i++) {

            System.out.println(
                    (i + 1) + ". "
                            + clientes.get(i).getNombre());
        }

        System.out.print("Seleccione cliente: ");
        int indice = InputUtil.leerInt() - 1;

        if (indice < 0 || indice >= clientes.size()) {

            System.out.println("Cliente inválido");
            return;
        }

        Cliente cliente = clientes.get(indice);

        System.out.println("Tipo de mascota");
        System.out.println("1. Perro");
        System.out.println("2. Gato");

        int tipo = InputUtil.leerInt();

        System.out.print("Nombre mascota: ");
        String nombre = sc.nextLine();

        System.out.print("Edad: ");
        int edad = InputUtil.leerInt();

        Mascota mascota;

        switch (tipo) {

            case 1:
                mascota = new Perro(nombre, edad);
                break;

            case 2:
                mascota = new Gato(nombre, edad);
                break;

            default:
                System.out.println("Tipo inválido");
                return;
        }

        cliente.agregarMascota(mascota);

        System.out.println("Mascota registrada");
    }

    private void mostrarDatos() {

        if (clientes.isEmpty()) {

            System.out.println("No existen clientes");
            return;
        }

        for (Cliente cliente : clientes) {

            System.out.println(
                    "\nCliente: "
                            + cliente.getNombre());

            List<Mascota> mascotas =
                    cliente.getMascotas();

            if (mascotas.isEmpty()) {

                System.out.println("Sin mascotas");
                continue;
            }



            for (Mascota mascota : mascotas) {

                mascota.mostrarInfo();

                mascota.hacerSonido();

                mascota.entrenar();


            }
        }
    }

    private void entrenarMascota() {

        if (clientes.isEmpty()) {
            System.out.println("No existen clientes");
            return;
        }

        for (Cliente cliente : clientes) {

            for (Mascota mascota : cliente.getMascotas()) {

                System.out.println(
                        "\nMascota: " +
                                mascota.getNombre());

                if (mascota instanceof Entrenable) {

                    ((Entrenable) mascota).entrenar();

                } else {

                    System.out.println(
                            "Esta mascota no puede ser entrenada");
                }
            }
        }
    }





}
