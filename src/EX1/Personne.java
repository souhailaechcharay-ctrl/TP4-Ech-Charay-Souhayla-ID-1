package EX1;

public class Personne {
	String nom;
	String prenom;
	int age;
	public Personne(String nom, String prenom, int age) {
		this.nom = nom;
		this.prenom = prenom;
		this.age = age;
	}
	public void afficherInformations() {
		System.out.print(nom + " " + prenom + " " + age);
	}
	public boolean estMajeur() {
		if(age>=18) 
			return true;
		else 
			return false;
	}
	public void sePresenter() {
		System.out.print("ja m'appelle " + nom + " " + prenom + " et j'ai " + age + "ans et je suis " );
		if(estMajeur()) System.out.println(" majeur");
		else System.out.println(" pas majeur");
	}
}
