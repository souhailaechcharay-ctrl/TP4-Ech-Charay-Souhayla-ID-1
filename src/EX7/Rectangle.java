package EX7;

public class Rectangle extends Forme {
	double largeur, hauteur;
    public Rectangle(double largeur, double hauteur) {
        this.largeur = largeur;
        this.hauteur = hauteur;
    }
    public double calculerSurface() {
        return largeur * hauteur;
    }
    public double calculerPerimetre() {
    	double s = 2 * (largeur + hauteur);
        return s;
    }
    public boolean validerDimensions() {
        return (largeur > 0) && (hauteur > 0);
    }
}
