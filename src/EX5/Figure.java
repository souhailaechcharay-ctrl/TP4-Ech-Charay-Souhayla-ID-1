package EX5;

public class Figure {
	public void dessiner() {
        System.out.println("Dessin d'une figure.");
    }
    public void deplacer(int x, int y) {
        System.out.println("Déplacement vers (" + x + ", " + y + ")");
    }
    public void redimensionner(double facteur) {
        System.out.println("Redimensionnement par facteur " + facteur);
    }
}
