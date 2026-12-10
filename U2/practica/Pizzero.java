package U2.practica;

import java.util.concurrent.Semaphore;

public class Pizzero implements Runnable {

    String estado;
    boolean trabajando;
    Semaphore mostradorPizza;

    public Pizzero() {
        trabajando = true;
    }

    @Override
    public void run() {
        while (trabajando) {
            try {

                System.out.println("pizzeros satisfechos: " + Cliente.pizzerosSatisfechos + " / " + Restaurante.clientesPizzas.size());
                if (Cliente.pizzerosSatisfechos >= Restaurante.clientesPizzas.size()) {
                    trabajando = false;
                    break;
                }

                estado = " ■ estirando la masa";
                Restaurante.imprimirLog("", estado, "");
                Thread.sleep(2000);

                estado = " ■ poniendo ingredientes";
                Restaurante.imprimirLog("", estado, "");

                Thread.sleep(1000);

                estado = " ■ cocinando la pizza";
                Restaurante.imprimirLog("", estado, "");
                Thread.sleep(5000);

                Restaurante.mostradorPizza.acquire();
                Restaurante.pizzasDisponibles++;
                Restaurante.imprimirLog("", " ■ pizza añadida. disp: " + Restaurante.pizzasDisponibles, "");

                Restaurante.mostradorPizza.release();

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                trabajando = false;
            }
        }
        Restaurante.imprimirLog("", " ■ pedidos de pizzas completados.", "");
    }
}
