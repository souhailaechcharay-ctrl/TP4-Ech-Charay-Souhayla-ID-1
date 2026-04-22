package EX8;

public class TestEX8 {
    public static void main(String[] args) {
    	Oiseau o = new Oiseau();
    	Avion a = new Avion();
        System.out.println("Oiseau");
        o.voler();
        o.changerAltitude(200);
        o.atterrir();
        o.migrer();
        o.construireNid();
        System.out.println("Avion");
        a.voler();
        a.embarquerPassagers(180);
        a.changerAltitude(10000);
        a.afficherAltitude();
        a.atterrir();
    }
}