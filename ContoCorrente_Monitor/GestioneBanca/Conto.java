package GestioneBanca;

class Conto {
    protected int saldo;
    private String nome;
    private String movimenti = "";

    public Conto(String nome, int saldo) {
        this.nome = nome;
        this.saldo = saldo;
    }

    synchronized int getSaldo() {
        return saldo;
    }

    synchronized void deposito(int somma) {
        saldo += somma;
        String s = Thread.currentThread().getName() + " Deposito:" + somma + " saldo:" + saldo;
        movimenti += s;
        System.out.println(nome + " - " + s);
    }

    synchronized void prelievo(int somma) {
        String s;
        if (saldo >= somma) {
            saldo -= somma;
            s = Thread.currentThread().getName() + " Prelievo:" + somma + " saldo:" + saldo;
        } else {
            s = Thread.currentThread().getName() + " Prelievo:" + somma + " RIFIUTATO (saldo:" + saldo + ")";
        }
        movimenti += s + "\n";
        System.out.println(nome + " - " + s);
    }

// storico movimenti prossimamete arriverà
}