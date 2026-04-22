package EX2;

public class Vehicule {
	String marque;
	public Vehicule (String marque) {
		this.marque = marque;
	}
	 public void afficherMarque() {
		 System.out.println("La marque de cette voiture est :" + marque);
	 }
	 public void demarrer() {
		 System.out.println(marque + " demarrer");
	 }
	 public void arreter() {
		 System.out.println(marque + " arreter");
	 }
}
