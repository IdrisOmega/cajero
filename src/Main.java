import java.util.*;

class Cliente extends Thread {
    private String nombre;

    public Cliente(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public void run() {
        System.out.println(nombre + " está haciendo ejecitandose");
        try {

            int tiempo = (int) (Math.random() * 3000) + 1000;

            Thread.sleep(tiempo);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println(nombre + " ha terminado");
    }

    public String getNombre() {
        return nombre;
    }
}

class Cajero extends Thread {
    private String nombre;
    private Cliente[] clientes;

    public Cajero(String nombre, Cliente[] clientes) {
        this.nombre = nombre;
        this.clientes = clientes.clone();
    }

    @Override
    public void run() {
        System.out.println(nombre + " ha comenzado a atender clientes.");
        for (Cliente cliente : clientes) {
            System.out.println(nombre + "el cliente " + cliente.getNombre()+" está siendo atendido");
            cliente.start();
            try {

                cliente.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            System.out.println(nombre + " ha terminado con el cliente" + cliente.getNombre());
        }
        System.out.println("" + nombre + " ha terminado de atender a todos sus clientes.");
    }
}

public class Main {
    public static void main(String[] args) {
        // Cajero 1 y sus 4 clientes
        Cliente[] clientes1 = {
                new Cliente("Pepe"),
                new Cliente("Rodrigo"),
                new Cliente("Emiliano"),
                new Cliente("2pack")
        };

        Cliente[] clientes2 = {
                new Cliente("Michael jackson"),
                new Cliente("Bruce wane"),
                new Cliente(" Chuk norris"),
                new Cliente("Perro sanchez")
        };

        Cajero cajero1 = new Cajero("Cajero 1", clientes1);
        Cajero cajero2 = new Cajero("Cajero 2", clientes2);


        cajero1.start();
        cajero2.start();

        try {
            cajero1.join();
            cajero2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("fin de la operación");
    }
}
