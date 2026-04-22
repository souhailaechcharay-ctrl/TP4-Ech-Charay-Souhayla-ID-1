package EX5;

public class Cercle extends Figure {
    double rayon;

    public Cercle(double rayon) {
        this.rayon = rayon;
    }
    public void dessiner() {
        System.out.println("Dessin d'un cercle de rayon " + rayon);
    }
    public double calculerPerimetre() {
    	double perimetre = 2 * Math.PI * rayon;
        return perimetre;
    }
    public double calculerSurface() {
    	double surface = Math.PI * rayon * rayon;
        return surface;
    }
}