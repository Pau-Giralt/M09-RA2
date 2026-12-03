public class Compte {

    // volatile perquè tots els fils vegin la instància ja construïda
    private static volatile Compte instancia;

    private float saldo;

    // Constructor privat: ningú de fora pot fer new Compte()
    private Compte() {
        this.saldo = 0.0f;
    }

    // Singleton amb double-checked locking: garanteix una única instància
    // encara que molts fils cridin getInstance() alhora
    public static Compte getInstance() {
        if (instancia == null) {
            synchronized (Compte.class) {
                if (instancia == null) {
                    instancia = new Compte();
                }
            }
        }
        return instancia;
    }

    public synchronized float getSaldo() {
        return saldo;
    }

    public synchronized void setSaldo(float saldo) {
        this.saldo = saldo;
    }
}
