package U2.practica;

public class Bocadillero implements Runnable {

    static boolean trabajando;
    String estado;

    public Bocadillero() {
        trabajando = true;
    }

    @Override
    public void run() {
        while (trabajando) {
            try {

                System.out.println("bocateros satisfechos: " + Cliente.bocaterosSatisfechos + " / " + Restaurante.clientesBocatas.size());
                if (Cliente.bocaterosSatisfechos >= Restaurante.clientesBocatas.size()) {
                    trabajando = false;
                    break;
                }

                estado = " · Cortando el pan";
                Restaurante.imprimirLog("", "", estado);
                Thread.sleep(1000);

                estado = " · Echando la mayonesa";
                Restaurante.imprimirLog("", "", estado);
                Thread.sleep(1000);

                estado = " · Poniendo ingredientes";
                Restaurante.imprimirLog("", "", estado);
                Thread.sleep(2000);

                estado = " · Envolviendo bocadillo";
                Restaurante.imprimirLog("", "", estado);
                Thread.sleep(3000);

                Restaurante.mostradorBocata.acquire();
                Restaurante.bocatasDisponibles++;
                Restaurante.imprimirLog("", "", " · bocata añadido. DISP: " + Restaurante.bocatasDisponibles);
                Restaurante.mostradorBocata.release();

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                trabajando = false;
            }
        }

        Restaurante.imprimirLog("", "", " · pedidos de bocadillos completados.");

    }
}
