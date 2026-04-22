package EX5;

public class TestEX5 {
	public static void main(String[] args) {
		Figure F1 = new Cercle(3);
		Figure F2 = new Triangle(6, 8, 10);
		Cercle c = new Cercle(5);
		Triangle t = new Triangle(3, 4, 5);
		F1.dessiner();
        F1.deplacer(1, 1);
        F2.dessiner();
        F2.redimensionner(1.5);
        System.out.println("Cercle");
        c.dessiner();
        c.deplacer(10, 20);
        c.redimensionner(2);
        System.out.println("Perimetre : " + c.calculerPerimetre());
        System.out.println("Surface   : " + c.calculerSurface());
        System.out.println("Triangle");
        t.dessiner();
        t.deplacer(5, 5);
        t.redimensionner(1.5);
        System.out.println("Perimetre : " + t.calculerPerimetre());
        System.out.println("Surface   : " + t.calculerSurface());
    }
}