package EX9;

public class VoitureElectrique extends Vehicule implements Electrique {
    int batterie;
    int autonomie;
    public VoitureElectrique(int batterie, int autonomie) {
        this.batterie = batterie;
        this.autonomie = autonomie;
    }
    public void demarrer() {
        System.out.println("Voiture electrique demarre");
    }
    public void charger() {
        batterie = 100;
        System.out.println("Batterie chargee");
    }
    public void verifierBatterie() {
        System.out.println("Batterie : " + batterie + "%");
    }
    public void afficherAutonomie() {
    	int s = (autonomie * batterie / 100);
        System.out.println("Autonomie restante : " + s + " km");
    }
    public void optimiserConsommation() {
        System.out.println("Mode eco active");
    }
}