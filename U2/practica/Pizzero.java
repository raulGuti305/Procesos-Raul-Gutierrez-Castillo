package U2.practica;

import java.util.concurrent.Semaphore;

public class Pizzero implements Runnable {

    String estado;
    boolean trabajando;
    Semaphore mostradorPizza;

    public Pizzero(Semaphore mostradorPizza) {
        trabajando = true;
        this.mostradorPizza = mostradorPizza;
    }

    @Override
    public void run() {
        while (trabajando) {
            try {
                estado = "estirando la masa...";
                System.out.println(estado);
                Thread.sleep(2000);

                estado = "poniendo los ingredientes...";
                System.out.println(estado);
                Thread.sleep(1000);

                estado = "cocinando la pizza...";
                System.out.println(estado);
                Thread.sleep(5000);

                mostradorPizza.acquire();
                Restaurante.pizzasEchas++;
                mostradorPizza.release();

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                trabajando = false;
            }
        }
    }
}
