package EX10;

public class Magazine extends Document implements Empruntable {
    int numero;
    String datePublication;

    public Magazine(String identifiant, String titre, String auteur, int numero, String datePublication) {
        super(identifiant, titre, auteur);
        this.numero = numero;
        this.datePublication = datePublication;
    }
    public int calculerDureeEmpruntMax() {
        return 7;
    }
    public boolean estDisponible() {
        return disponible;
    }
    public void reserver() {
        System.out.println("Magazine " + titre + " reserve");
    }
    public boolean estRecent() {
        return datePublication.contains("2025") || datePublication.contains("2026");
    }
    public void afficherEdition() {
        System.out.println("Edition numero " + numero + " et le date de publication est " + datePublication);
    }
}