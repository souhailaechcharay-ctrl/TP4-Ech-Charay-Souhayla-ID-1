package EX1;

public class Test {
	public static void main(String[] args) {
		Personne P1 = new Etudiant("Ech-Charay","Souhayla",20,"BAC+3",10f);
		Etudiant E2 = new Etudiant("Ech-Charay","Yassine",17,"BAC",18.45f);
		Etudiant E3 = new Etudiant("Tahori","zakariya",22,"BAC+2",8.80f);
		P1.sePresenter();
		E2.afficherProfil();
		E3.afficherProfil();
    }
}