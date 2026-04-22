package EX10;

public class Livre extends Document implements Empruntable {
    int nombreDePages;
    String genre;
    public Livre(String identifiant, String titre, String auteur, int nombreDePages, String genre) {
        super(identifiant, titre, auteur);
        this.nombreDePages = nombreDePages;
        this.genre = genre;
    }
    public int calculerDureeEmpruntMax() {
        return 21;
    }
    public boolean estDisponible() {
        return disponible;
    }
    public void reserver() {
        System.out.println(titre + " reserve");
    }
    public void afficherDetails() {
        afficherInformations();
        System.out.println("Le nbrs de pages : " + nombreDePages + "et le genre : " + genre);
    }
    public void recommander() {
        System.out.println("Recommande : " + titre + " (" + genre + ")");
    }
}