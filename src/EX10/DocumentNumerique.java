package EX10;

public class DocumentNumerique extends Document implements Consultable {
    String format;
    double tailleFichier;

    public DocumentNumerique(String identifiant, String titre, String auteur, String format, double tailleFichier) {
        super(identifiant, titre, auteur);
        this.format = format;
        this.tailleFichier = tailleFichier;
    }
    public int calculerDureeEmpruntMax() {
        return 14;
    }
    public void consulter() {
        System.out.println("Consultation en ligne : " + titre);
    }
    public void afficherResume() {
        System.out.println("Resume de : " + titre + " format " + format);
    }

    public void telecharger() {
        System.out.println(titre + " telecharge (" + tailleFichier + " MB)");
    }

    public void afficherTaille() {
        System.out.println("La taille est " + tailleFichier + " MB");
    }
}