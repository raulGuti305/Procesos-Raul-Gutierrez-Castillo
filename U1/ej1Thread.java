package U1;

import java.util.ArrayList;
import java.util.List;

public class ej1Thread {
    public static void main(String[] args) {
        Hilo hilo1 = new Hilo(15);
        hilo1.start();
    }
}

class Hilo extends Thread {
    int n;

    Hilo(int num) {
        n = num;
    }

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
