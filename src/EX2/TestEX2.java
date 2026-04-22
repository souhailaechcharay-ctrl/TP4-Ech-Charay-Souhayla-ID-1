package EX2;

public class TestEX2 {
	public static void main(String[] args) {
		Voiture V1= new Voiture("Renault",5,"Essence");
		V1.afficherDetails();
		V1.afficherMarque();
		V1.demarrer();
		V1.klaxonner();
		V1.arreter();
	}
}
// appel explicite avec super