package U2.practica;

public class Cliente implements Runnable {

    private int preferenciaRndm;
    private String preferencia;
    private static int numClientes;

    Cliente() {
        preferenciaRndm = (int) (Math.random() * 2);
        preferencia = preferenciaRndm == 1 ? "pizza" : "bocata";

        numClientes++;
        // System.out.println("Soy elcliente " + numClientes);
    }

    @Override
    public void run() {
        // System.out.println("ejecutando cliente... " + numClientes);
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

}
