package EX7;

public class TestEX7 {
    public static void main(String[] args) {
    	Rectangle r = new Rectangle(5, 8);
    	Cercle c = new Cercle(4);
        System.out.println("Rectangle");
        r.afficherDescription();
        System.out.println("Perimetre : " + r.calculerPerimetre());
        if(c.validerDimensions())
        	System.out.println("Dimensions valides");
        else 
        	System.out.println("Dimensions invalides");
        System.out.println("Cercle");
        c.afficherDescription();
        System.out.println("Perimetre : " + c.calculerPerimetre());
        if(c.validerDimensions())
        	System.out.println("Dimensions valides");
        else 
        	System.out.println("Dimensions invalides");
        System.out.println("Comparaison");
        r.comparerSurface(c);
    }
}
