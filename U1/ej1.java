package U1;

import java.util.ArrayList;
import java.util.List;

public class ej1 {
    public static void main(String[] args) {
        new Hfibbo(10);
        System.out.println("hola desde el hilo principal [main]");
    }
}

class Hfibbo implements Runnable {
    int n = 0;

    public Hfibbo(int numero) {
        Thread hilo = new Thread(this, "Hilo fibbo");
        n = numero;

        hilo.run();
    }

    @Override
    public void run() {
        List<Integer> listafibbo = new ArrayList<>();
        listafibbo.add(1);
        listafibbo.add(1);

        int actual, anterior = 1;

        for (int i = 1; i < n; i++) {
            actual = listafibbo.get(i);
            listafibbo.add(actual + anterior);
            anterior = listafibbo.get(i);
        }

        System.out.println(listafibbo);
    }

}
