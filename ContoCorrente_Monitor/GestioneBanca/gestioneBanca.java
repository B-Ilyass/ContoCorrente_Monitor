package GestioneBanca;

public class gestioneBanca {
    public static void main(String args[]) {
        System.out.println(" E' mattina e apre la banca");
        Conto conto1 = new Conto("Conto1", 50);
        Conto conto2 = new Conto("Conto2", 100);

        // tre correntisti
        GestioneBanca.Cliente c1 = new Cliente("Mario", conto1);
        Cliente c2 = new Cliente("Luisa", conto1);
        Cliente c3 = new Cliente("Paolo", conto1);
        // due correntisti
        Cliente c4 = new Cliente("Anna", conto2);
        Cliente c5 = new Cliente("Giulia", conto2);

        c1.start();
        c2.start();
        c3.start();
        c4.start();
        c5.start();

        try {
            c1.join();
            c2.join();
            c3.join();
            c4.join();
            c5.join();
        } catch (InterruptedException e) {
            System.err.println("Errore nel join");
        }

        // Movimenti storico ..
        System.out.println("Chiusura banca");
    }
}