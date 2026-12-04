package U2.practica;

import java.util.concurrent.Semaphore;

public class Bocadillero implements Runnable {

    boolean trabajando;
    Semaphore mostradorBocata;
    String estado;

    public Bocadillero(Semaphore mostradorBocata) {
        trabajando = true;
        this.mostradorBocata = mostradorBocata;
    }

    @Override
    public void run() {
        while (trabajando) {
            try {
                estado = "Cortando el pan...";
                System.out.println(estado);
                Thread.sleep(1000);

                estado = "Echando mayonesa en el pan...";
                System.out.println(estado);
                Thread.sleep(1000);

                estado = "Poniendo el resto de ingredientes...";
                System.out.println(estado);
                Thread.sleep(2000);

                estado = "Envolviendo el bocadillo...";
                System.out.println(estado);
                Thread.sleep(3000);

                mostradorBocata.acquire();
                Restaurante.bocatasEchos++;
                mostradorBocata.release();

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                trabajando = false;
            }
        }

    }
}
