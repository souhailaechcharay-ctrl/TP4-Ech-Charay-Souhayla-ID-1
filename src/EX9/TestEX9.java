package EX9;

public class TestEX9 {
    public static void main(String[] args) {
    	VoitureElectrique v = new VoitureElectrique(80, 400);
    	Moto m = new Moto("103");
        System.out.println("Voiture Electrique");
        v.demarrer();
        v.accelerer(50);
        v.accelerer(30);
        v.freiner(20);
        v.verifierBatterie();
        v.afficherAutonomie();
        v.optimiserConsommation();
        v.charger();
        v.verifierBatterie();
        System.out.println("Moto");
        m.demarrer();
        m.accelerer(100);
        m.faireRoueArriere();
        m.afficherTypeMoto();
        m.freiner(60);
    }
}