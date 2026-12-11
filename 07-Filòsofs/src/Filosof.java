import java.util.Random;

public class Filosof extends Thread {

    private static final Random RANDOM = new Random();

    private Forquilla forquillaEsquerra;
    private Forquilla forquillaDreta;
    private int gana;

    public Filosof(String nom) {
        super(nom);
        this.gana = 0;
    }

    public Forquilla getForquillaEsquerra() {
        return forquillaEsquerra;
    }

    public void setForquillaEsquerra(Forquilla forquillaEsquerra) {
        this.forquillaEsquerra = forquillaEsquerra;
    }

    public Forquilla getForquillaDreta() {
        return forquillaDreta;
    }

    public void setForquillaDreta(Forquilla forquillaDreta) {
        this.forquillaDreta = forquillaDreta;
    }

    public int getGana() {
        return gana;
    }

    private void esperar(int minim, int maxim) {
        try {
            Thread.sleep(minim + RANDOM.nextInt(maxim - minim + 1));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public void pensar() {
        System.out.println("Filòsof: " + getName() + " pensant");
        esperar(1000, 2000);
    }

    public void menjar() {
        while (true) {
            if (!forquillaEsquerra.isEnUs()) {
                forquillaEsquerra.setEnUs(true);
                System.out.println("Filòsof: " + getName() + " agafa la forquilla esquerra " + forquillaEsquerra.getNumero());
                if (!forquillaDreta.isEnUs()) {
                    forquillaDreta.setEnUs(true);
                    System.out.println("Filòsof: " + getName() + " agafa la forquilla dreta " + forquillaDreta.getNumero());
                    System.out.println("Filòsof: " + getName() + " menja");
                    gana = 0;
                    esperar(1000, 2000);
                    forquillaDreta.setEnUs(false);
                    forquillaEsquerra.setEnUs(false);
                    System.out.println("Filòsof: " + getName() + " ha acabat de menjar");
                    return;
                }
                forquillaEsquerra.setEnUs(false);
                System.out.println("Filòsof: " + getName() + " deixa l'esquerra(" + forquillaEsquerra.getNumero() + ") i espera (dreta ocupada)");
            }
            gana++;
            System.out.println("Filòsof: " + getName() + " gana=" + gana);
            esperar(500, 1000);
        }
    }

    @Override
    public void run() {
        while (true) {
            menjar();
            pensar();
        }
    }
}
