package U2.practica;

public class Cliente implements Runnable {

    public static int getNumClientes() {
        return numClientes;
    }

    public static void setNumClientes(int numClientes) {
        Cliente.numClientes = numClientes;
    }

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
        preferencia = preferenciaRndm == 1 ? "P" : "B";
        numClientes++;
        idCliente = (numClientes < 10) ? "C0" + numClientes : "C" + numClientes;

        Restaurante.imprimirLog(idCliente + ": quiero " + comidasAPedir + " " + preferencia, "", "");
    }

    @Override
    public void run() {
        try {
            (preferenciaRndm == 1 ? Restaurante.ColaPizza : Restaurante.ColaBocata).acquire();

            while (comidasPedidas < comidasAPedir) {

                try {
                    if (preferenciaRndm == 1) {
                        Restaurante.mostradorPizza.acquire();
                        Restaurante.pizzasDisponibles--;
                    } else {
                        Restaurante.mostradorBocata.acquire();
                        Restaurante.bocatasDisponibles--;
                    }
                    comidasPedidas++;
                    Restaurante.imprimirLog(idCliente + ": Tengo " + comidasPedidas + ". Quiero " + comidasAPedir + " " + preferencia, "", "");

                    if (preferenciaRndm == 1) {
                        if (Restaurante.pizzasDisponibles <= 0) {
                            Restaurante.mostradorPizza.release();
                            Restaurante.imprimirLog(idCliente + ": Esperando más pizzas.", "", "");
                            Thread.sleep(10000);
                        }

                    } else {
                        if (Restaurante.bocatasDisponibles <= 0) {
                            Restaurante.mostradorBocata.release();
                            Restaurante.imprimirLog(idCliente + ": Esperando más bocatas.", "", "");
                            Thread.sleep(10000);

                        }
                    }

                } catch (Exception e) {
                    System.err.println(e.getMessage());
                }
            }

            if (preferenciaRndm == 1) {
                if (Restaurante.pizzasDisponibles <= 0) {
                    Restaurante.pizzasVendidas++;
                    Restaurante.cajaRestaurante += comidasAPedir * Restaurante.precioPizza;
                    Restaurante.mostradorPizza.release();
                }

            } else {
                if (Restaurante.bocatasDisponibles <= 0) {
                    Restaurante.bocatasVendidos++;
                    Restaurante.cajaRestaurante += comidasAPedir * Restaurante.precioBocata;
                    Restaurante.mostradorBocata.release();
                }
            }

            Restaurante.imprimirLog(idCliente + ": Terminé. Muchas gracias!", "", "");
            (preferenciaRndm == 1 ? Restaurante.ColaPizza : Restaurante.ColaBocata).release();

            if (preferenciaRndm == 1) {
                pizzerosSatisfechos++;
            } else {
                bocaterosSatisfechos++;
            }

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

}
