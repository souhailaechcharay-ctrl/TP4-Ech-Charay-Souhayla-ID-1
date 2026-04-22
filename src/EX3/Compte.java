package EX3;

public class Compte {
	double solde;
	public Compte(double solde) {
        this.solde = solde;
    }
	public void deposer(double montant) {
		solde = solde + montant;
		System.out.println("operation de depot valider avec succes");
	}
	public void retirer(double montant) {
		if(solde < montant) {
			System.out.println("votre solde est insuffisante pour l'operation demande");
		}
		else {
			solde = solde - montant;
			System.out.println("operation de retrait valider avec succes");
		}
	}
	public void consulterSolde() {
		System.out.println("Votre solde est : " + solde + "DHs");
	}
	public void afficher() {
        System.out.println("Solde de Compte est : " + solde + "DHs");
    }
}
