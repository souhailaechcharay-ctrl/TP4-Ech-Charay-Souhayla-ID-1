package EX10;

public abstract class Document {
    String identifiant;
    String titre;
    String auteur;
    boolean disponible;
    public Document(String identifiant, String titre, String auteur) {
        this.identifiant = identifiant;
        this.titre = titre;
        this.auteur = auteur;
        this.disponible = true;
    }
    public void emprunter() {
        if (disponible) {
            disponible = false;
            System.out.println(titre + " emprunte");
        } else {
            System.out.println(titre + " non disponible");
        }
    }
    public void retourner() {
        disponible = true;
        System.out.println(titre + " retourne");
    }
    public void afficherInformations() {
        System.out.println(identifiant + " - " + titre + " - " + auteur +
                " Disponible : " + disponible);
    }
    public abstract int calculerDureeEmpruntMax();
}
