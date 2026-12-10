package U2.practica;

public class Cliente implements Runnable {

    private int preferenciaRndm;
    private String preferencia;

    private final String idCliente;

    private final int comidasAPedir;
    private int comidasPedidas;

    private static int numClientes;

    public static int pizzerosSatisfechos;
    public static int bocaterosSatisfechos;

    Cliente() {
        comidasAPedir = (int) (Math.random() * 4) + 1;
        preferenciaRndm = (int) (Math.random() * 2);
        preferencia = preferenciaRndm == 1 ? "Pizzas" : "Bocatas";
        numClientes++;
        idCliente = (numClientes < 10) ? "C0" + numClientes : "C" + numClientes;
    }

    @Override
    public void run() {
        try {
            (preferenciaRndm == 1 ? Restaurante.ColaPizza : Restaurante.ColaBocata).acquire();
            Restaurante.imprimirLog(idCliente + ": quiero " + comidasAPedir + " " + preferencia, "", "");

            // mientras que las ccomidas pedidas sean menores a las que quieran pedir:
            while (comidasPedidas < comidasAPedir) {
                try {

                    // llamamos al semaforo del mostrador de productos
                    (preferenciaRndm == 1 ? Restaurante.mostradorPizza : Restaurante.mostradorBocata).acquire();

                    // Imprimimos el estado del pedido del cliente
                    // si quiere pizza...
                    if (preferenciaRndm == 1) {

                        // Si no quedan pizzas:
                        // soltamos el semáforo, imprimimos y dormimos los 10s
                        if (Restaurante.pizzasDisponibles <= 0) {
                            Restaurante.mostradorPizza.release();
                            Restaurante.imprimirLog(idCliente + ": Esperando más pizzas.", "", "");
                            Thread.sleep(10000);

                            // Si quedan pizzas:
                            // restamos una pizza disponible
                        } else {
                            Restaurante.pizzasDisponibles--;
                            comidasPedidas++;
                            Restaurante.mostradorPizza.release();
                        }

                        // Si quiere bocata...
                    } else {

                        // Si no quedan bocadillos:
                        // soltamos el semáforo, imprimimos y dormimos los 10s
                        if (Restaurante.bocatasDisponibles <= 0) {
                            Restaurante.mostradorBocata.release();
                            Restaurante.imprimirLog(idCliente + ": Esperando más bocatas.", "", "");
                            Thread.sleep(10000);

                            // Si quedan bocadillos:
                            // restamos un bocata disponible
                        } else {
                            Restaurante.bocatasDisponibles--;
                            comidasPedidas++;
                            Restaurante.mostradorBocata.release();

                        }
                    }

                    Restaurante.imprimirLog(idCliente + ": Tengo " + comidasPedidas + "/" + comidasAPedir + " " + preferencia, "", "");

                } catch (Exception e) {
                    System.err.println(e.getMessage());
                }
            }

            Restaurante.caja.acquire();
            if (preferenciaRndm == 1) {
                Restaurante.mostradorPizza.acquire();
                Restaurante.pizzasVendidas += comidasAPedir;
                pizzerosSatisfechos++;
                Restaurante.cajaRestaurante += comidasAPedir * Restaurante.precioPizza;
                Restaurante.mostradorPizza.release();

            } else {
                Restaurante.mostradorBocata.acquire();
                Restaurante.bocatasVendidos += comidasAPedir;
                bocaterosSatisfechos++;
                Restaurante.cajaRestaurante += comidasAPedir * Restaurante.precioBocata;
                Restaurante.mostradorBocata.release();
            }
            Restaurante.caja.release();

            Restaurante.imprimirLog(idCliente + ": Terminé. Muchas gracias!", "", "");
            (preferenciaRndm == 1 ? Restaurante.ColaPizza : Restaurante.ColaBocata).release();

        } catch (InterruptedException e) {
            System.err.println(e.getMessage());
        }
    }

    public int getPreferenciaRndm() {
        return preferenciaRndm;
    }

    public void setPreferenciaRndm(int preferenciaRndm) {
        this.preferenciaRndm = preferenciaRndm;
    }

    public String getPreferencia() {
        return preferencia;
    }

    public void setPreferencia(String preferencia) {
        this.preferencia = preferencia;
    }

    public int getComidasPedidas() {
        return comidasPedidas;
    }

    public void setComidasPedidas(int comidasPedidas) {
        this.comidasPedidas = comidasPedidas;
    }

    public static int getNumClientes() {
        return numClientes;
    }

    public static void setNumClientes(int numClientes) {
        Cliente.numClientes = numClientes;
    }
}
