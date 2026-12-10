package U2.practica;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.Semaphore;

public class Restaurante {

    static boolean abierto = true;

    // Declarar semaforos
    static Semaphore ColaPizza = new Semaphore(1);
    static Semaphore ColaBocata = new Semaphore(1);

    static Semaphore mostradorPizza = new Semaphore(1);
    static Semaphore mostradorBocata = new Semaphore(1);

    static Semaphore caja = new Semaphore(1);

    static int pizzasDisponibles = 0;
    static int bocatasDisponibles = 0;

    static int cajaRestaurante = 0;

    static int precioPizza = 12;
    static int precioBocata = 6;

    static int pizzasVendidas = 0;
    static int bocatasVendidos = 0;

    // Clientes separados por colas
    static List<Cliente> clientesPizzas = new ArrayList<>();
    static List<Cliente> clientesBocatas = new ArrayList<>();

    public static void main(String[] args) {

        try (Scanner scanner = new Scanner(System.in)) {
            int numClintes;
            System.out.print("Introduce el numero de clientes esperados en la simulación: ");
            numClintes = scanner.nextInt();

            Thread[] clientes = new Thread[numClintes];
            for (int i = 0; i < clientes.length; i++) {
                Cliente cliente = new Cliente();
                (cliente.getPreferenciaRndm() == 1 ? clientesPizzas : clientesBocatas).add(cliente);

                clientes[i] = new Thread(cliente);
                clientes[i].start();
            }

            // Iniciar cocineros
            Pizzero pizzero = new Pizzero();
            Thread hiloPizzero = new Thread(pizzero);
            hiloPizzero.start();

            Bocadillero bocadillero = new Bocadillero();
            Thread hiloBocadillero = new Thread(bocadillero);
            hiloBocadillero.start();

            hiloPizzero.join();
            hiloBocadillero.join();

            System.out.println("En total la caja es de: " + cajaRestaurante);
            System.out.println("bocatas (v/D): " + bocatasVendidos + " / " + bocatasDisponibles + "    | Pizzas (v/D): " + pizzasVendidas + " / " + pizzasDisponibles);

        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    public static void imprimirLog(String colCliente, String colPizzero, String colBocatero) {
        System.out.printf("| %-45s | %-45s | %-45s |%n", colCliente, colPizzero, colBocatero);
    }
}
