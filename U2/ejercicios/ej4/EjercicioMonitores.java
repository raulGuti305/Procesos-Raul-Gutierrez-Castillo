
public class EjercicioMonitores {

    static final int REPETICIONES = 1 ;   // cuántas veces se repite la frase
    static String cadena;                     // compartido: solo se LEE
    static int cantidad = 0;                  // compartido: se ESCRIBE -> sección crítica

    static class Contador implements Runnable {

        char letra; // la vocal que busca ESTE hilo

        Contador(char l) {
            letra = l;
        }

        @Override
        public synchronized void run() {
            for (int i = 0; i < cadena.length(); i++) {
                if (cadena.charAt(i) == letra) {
                    // Sección crítica protegida por el monitor:
                    // solo un hilo puede entrar aquí a la vez
                    cantidad++;

                }
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        cadena = "en un lugar de la mancha de cuyo nombre no quiero acordarme "
                .repeat(REPETICIONES);

        char[] vocales = {'a', 'e', 'i', 'o', 'u'};
        Thread[] hilos = new Thread[5];

        // 1. Crear y arrancar los 5 hilos a la vez (ejecución concurrente)
        for (int i = 0; i < vocales.length; i++) {
            Contador contador = new Contador(vocales[i]);
            hilos[i] = new Thread(contador);
            hilos[i].start();
            hilos[i].join();
        }

        System.out.println("Se han encontrado " + cantidad + " vocales (deberían ser "
                + 22 * REPETICIONES + ")");
    }
}
