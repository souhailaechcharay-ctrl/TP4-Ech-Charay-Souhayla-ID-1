package EX7;

public class Cercle extends Forme {
    double rayon;

    public Cercle(double rayon) {
        this.rayon = rayon;
    }
    public double calculerSurface() {
    	double s = Math.PI * rayon * rayon;
        return s;
    }
    public double calculerPerimetre() {
    	double p = 2 * Math.PI * rayon;
        return p;
    }
    public boolean validerDimensions() {
        return rayon > 0;
    }
}