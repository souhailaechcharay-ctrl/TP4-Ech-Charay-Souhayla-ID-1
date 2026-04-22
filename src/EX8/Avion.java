package EX8;

public class Avion implements Volant {
    int altitude;
    public void voler() {
        System.out.println("Avion decolle");
    }
    public void atterrir() {
        System.out.println("Avion atterrit sur la piste");
    }
    public void changerAltitude(int altitude) {
        System.out.println("Avion change d'altitude : " + altitude + " m");
    }
    public void embarquerPassagers(int nb) {
        System.out.println(nb + " passagers embarquent dans l'avion");
    }
    public void afficherAltitude() {
        System.out.println("Altitude actuelle : " + altitude + " m");
    }
}