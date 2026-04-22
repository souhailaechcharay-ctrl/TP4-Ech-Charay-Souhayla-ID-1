package EX8;

public class Oiseau implements Volant {
    public void voler() {
        System.out.println("Oiseau vole");
    }
    public void atterrir() {
        System.out.println("Oiseau attirrit sur une branche");
    }
    public void changerAltitude(int altitude) {
        System.out.println("Oiseau monte a " + altitude + " m");
    }
    public void migrer() {
        System.out.println("Oiseau migre");
    }
    public void construireNid() {
        System.out.println("Oiseau construit son nid");
    }
}