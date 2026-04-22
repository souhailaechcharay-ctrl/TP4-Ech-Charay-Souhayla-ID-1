package EX9;

public abstract class Vehicule {
    int vitesse;
    public void accelerer(int v) {
        vitesse += v;
        System.out.println("Accelerer vitesse : " + vitesse + " km/h");
    }
    public void freiner(int v) {
        vitesse = Math.max(0, vitesse - v);
        System.out.println("Freiner vitesse : " + vitesse + " km/h");
    }
    public abstract void demarrer();
}
