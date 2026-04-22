package EX5;

public class Triangle extends Figure {
    double a, b, c;
    public Triangle(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }
    public void dessiner() {
        System.out.println("Dessin d'un triangle de côtés " + a + ", " + b + ", " + c);
    }
    public double calculerPerimetre() {
    	double per = a + b + c;
        return per;
    }
    public double calculerSurface() {
        double s = calculerPerimetre() / 2;
        double sur = Math.sqrt(s * (s - a) * (s - b) * (s - c));
        return sur;
    }
}