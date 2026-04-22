package EX3;

public class TestEX3 {
	public static void main(String[] args) {
		double frais;
		CompteCourant C1 = new CompteCourant(2000.0, 1000.0);
		CompteCourant C2 = new CompteCourant(2000.0, 1000.0);
		CompteCourant C3 = new CompteCourant(2000.0, 1000.0);
		CompteEpargne C4 = new CompteEpargne(5000.0, 3.5);
		System.out.println("Compte 1 :");
		C1.autoriserDecouvert(1000);
		C1.afficherCC();
		System.out.println("Compte 2 :");
		C2.autoriserDecouvert(2500);
		frais = C2.calculerFrais();
		System.out.println("Les frais sont :" + frais);
		C2.afficherCC();
		System.out.println("Compte 3 :");
		C3.autoriserDecouvert(5000);
		C3.afficherCC();
		System.out.println("Compte 4 :");
		C4.calculerInterets();
		C4.ajouterInterets();
		C4.afficherCE();
	}
}
