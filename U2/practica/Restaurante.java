package U2.practica;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.Semaphore;

public class Restaurante {

    static boolean abierto = true;
    // static int pizzasVendidas;
    // static int bocatasVendidas;


    static int pizzasEchas = 0;
    static int bocatasEchos = 0;


    public static void main(String[] args) {
        int numClintes;
        
        
        // Declarar semaforos
        // Semaphore ColaBocata = new Semaphore(1);
        // Semaphore ColaPizza = new Semaphore(1);
        
        Semaphore mostradorBocata = new Semaphore(1);
        Semaphore mostradorPizza = new Semaphore(1);
        
        Bocadillero bocadillero = new Bocadillero(mostradorBocata);
        Pizzero pizzero = new Pizzero(mostradorPizza);

        pizzero.run();
        bocadillero.run();

        List<Cliente> clientesPizzas = new ArrayList<>();
        List<Cliente> clientesBocatas = new ArrayList<>();

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Introduce el numero de clientes esperados en la simulación: ");
            numClintes = scanner.nextInt();

            Thread[] clientes = new Thread[numClintes];
            for (int i = 0; i < clientes.length; i++) {
                Cliente cliente = new Cliente();
                (cliente.getPreferencia().equals("pizza") ? clientesPizzas : clientesBocatas).add(cliente);

                clientes[i] = new Thread(cliente);
                clientes[i].start();
            }



        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }
}
