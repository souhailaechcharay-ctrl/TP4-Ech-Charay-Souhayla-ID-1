package EX10;

public class TestEX10 {
    public static void main(String[] args) {
    	
        Document[] catalogue = new Document[6];
        catalogue[0] = new Livre("L01", "Clean Code", "Robert Martin", 431, "Informatique");
        catalogue[1] = new Livre("L02", "Design Patterns", "Gang of Four", 395, "Informatique");
        catalogue[2] = new Magazine("M01", "Science & Vie", "Rédaction", 1200, "2026-03");
        catalogue[3] = new Magazine("M02", "National Geographic", "Rédaction", 532, "2025-11");
        catalogue[4] = new DocumentNumerique("D01", "Programmation C", "Charay", "PDF", 2.5);
        catalogue[5] = new DocumentNumerique("D02", "Algorithmes", "Cormen", "EPUB", 5.8);
        Utilisateur u1 = new Utilisateur("U01", "Souhayla");
        System.out.println("Catalogue complet");
        for (int i = 0; i < catalogue.length; i++) {
            catalogue[i].afficherInformations();
            System.out.println("Duree max : " + catalogue[i].calculerDureeEmpruntMax() + " jours");
            System.out.println();
        }
        System.out.println("Livre");
        Livre l = (Livre) catalogue[0];
        l.afficherDetails();
        l.recommander();
        System.out.println("Magazine");
        Magazine m = (Magazine) catalogue[2];
        m.afficherEdition();
        System.out.println("Récent : " + m.estRecent());
        System.out.println("Document Numerique");
        DocumentNumerique dn = (DocumentNumerique) catalogue[4];
        dn.consulter();
        dn.telecharger();
        dn.afficherTaille();
        System.out.println("Emprunt");
        u1.emprunterDocument(catalogue[0]);  
        u1.emprunterDocument(catalogue[4]);  
        u1.afficherHistorique();
        System.out.println("Retour");
        u1.retournerDocument(catalogue[0]);
        catalogue[0].afficherInformations();
        System.out.println("Recherche par titre : 'Java'");
        for (int i = 0; i < catalogue.length; i++) {
            if (catalogue[i].titre.toLowerCase().contains("java")) {
                catalogue[i].afficherInformations();
            }
        }
        System.out.println("Documents disponibles");
        for (int i = 0; i < catalogue.length; i++) {
            if (catalogue[i].disponible) {
                System.out.println(catalogue[i].titre + " est disponible");
            }
        }
    }
}