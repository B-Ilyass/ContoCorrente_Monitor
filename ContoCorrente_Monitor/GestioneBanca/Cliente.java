package GestioneBanca;

import java.util.Random;

class Cliente extends Thread {
    Conto conto;
    int noperazioni;
    Random random = new Random();

    Cliente(String nome, Conto c) {
        super(nome);
        conto = c;
        noperazioni = 5;
    }

    @Override
    public void run() {
        int i = 0;
        while (i < noperazioni) {
            int somma = 1 + random.nextInt(200);
            if (random.nextInt(2) == 0) {
                conto.deposito(somma);
            } else {
                conto.prelievo(somma);
            }
            i++;
        }
    }
}