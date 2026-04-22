package EX9;

public class Moto extends Vehicule {
    String typeMoto;
    public Moto(String typeMoto) {
        this.typeMoto = typeMoto;
    }
    public void demarrer() {
        System.out.println("La moto demarre");
    }
    public void faireRoueArriere() {
        System.out.println("Roue arriere");
    }
    public void afficherTypeMoto() {
        System.out.println("Le type de moto est " + typeMoto);
    }
}