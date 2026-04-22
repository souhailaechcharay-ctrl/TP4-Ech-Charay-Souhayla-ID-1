package EX2;

public class Voiture extends Vehicule {
	int NbrPortes;
	String Carburant;
	public Voiture (String marque, int NbrPortes, String Carburant) {
		super(marque);// pour tester le comportement avec appel explicite au constructeur parent
		this.NbrPortes = NbrPortes;
		this.Carburant = Carburant;
	}
	public void afficherDetails() {
		System.out.println("La voiture " + marque + " a " + NbrPortes + "portes et pour le carburant elle utilise " + Carburant );
	}
	public void klaxonner() {
		 System.out.println(marque + " klaxonner");
	 }
}
