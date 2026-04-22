package EX3;

public class CompteEpargne extends Compte {
	double tauxInterets;
	public CompteEpargne(double solde, double tauxInterets) {
		super(solde);
		this.tauxInterets = tauxInterets;
	}

	public double calculerInterets() {
		double interets = solde * (tauxInterets / 100);
		return interets;
	}
	public void ajouterInterets() {
		double interets = calculerInterets();
		solde = solde + interets;
		System.out.println("une somme de " + interets + "DHs a ete ajouter a votre solde");
	}
	public void afficherCE() {
        System.out.println("Solde de Compte Epargne est : " + solde + "DHs");
    }
}
