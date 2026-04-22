package EX1;

public class Etudiant extends Personne {
	String nvEtud;
	float moy;
	public Etudiant (String nom, String prenom, int age, String nvEtud, float moy) {
		super(nom,prenom,age);
		this.nvEtud = nvEtud;
		this.moy = moy;
	}
	public void calculerMention() {
		if(moy<7) {
			System.out.println("note eliminatoire");
			return;
		}
		if(moy<12) {
			System.out.println("insuffisante");
			return;
		}
		if(moy<14) {
			System.out.println("assez bien");
			return;
		}
		if(moy<18) {
			System.out.println("bien");
			return;
		}
		if(moy>=18) {
			System.out.println("tres bien");
			return;
		}
	}
	public void estAdmis() {
		if(moy>=12) {
			System.out.println("validé");
			return;
		}
		System.out.println("n'a pas validé");
	}
	public void afficherProfil() {
		afficherInformations();
		System.out.print(" qui etudie en " + nvEtud + " a ");
		estAdmis();
	}
}
