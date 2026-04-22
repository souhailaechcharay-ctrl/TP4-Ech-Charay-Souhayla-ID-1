package EX10;

public class Utilisateur {
    String identifiant;
    String nom;
    Document[] historique;
    int nbDocuments;
    public Utilisateur(String identifiant, String nom) {
        this.identifiant = identifiant;
        this.nom = nom;
        this.historique = new Document[10];
        this.nbDocuments = 0;
    }
    public void emprunterDocument(Document d) {
        if (nbDocuments < historique.length) {
            d.emprunter();
            historique[nbDocuments] = d;
            nbDocuments++;
        } else {
            System.out.println("Historique plein, impossible d'emprunter.");
        }
    }
    public void retournerDocument(Document d) {
        d.retourner();
    }
    public void afficherHistorique() {
        System.out.println("Historique de " + nom + " :");
        for (int i = 0; i < nbDocuments; i++) {
            System.out.println(" - " + historique[i].titre);
        }
    }
}