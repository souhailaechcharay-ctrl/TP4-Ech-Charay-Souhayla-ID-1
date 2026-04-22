package EX3;

public class CompteCourant extends Compte {
	double limite;
	public CompteCourant(double solde, double limite) {
		super(solde);
		this.limite = limite;
	}
	public void autoriserDecouvert(double montant) {
		if(solde >= montant) {
			solde = solde - montant;
			System.out.println("operation de decouvert validee avec succe");
		}
		else {
			if((montant-solde) <= limite) {
			solde = solde - montant;
			System.out.println("Solde insuffisant .Votre solde maintenant est " + solde + "DHs");
			}
			else
				System.out.println("Limite de découvert dépassée");
		}
	}
	public double calculerFrais() {
		double frais;
		frais = (solde < 0)? Math.abs(solde) * 0.02 : 0;
		return frais;
	}
	public void afficherCC() {
        System.out.println("Solde de Compte Courant est : " + solde + "DHs");
    }
}
