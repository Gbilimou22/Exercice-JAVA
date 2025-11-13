//Défintion de la classe Rectangle 
class Rectangle {
    
    //défintion des champs 
    private int lon;
    private int larg;

    //Définition des méthodes 
    public void initialise(int a, int b) {
        lon = a;
        larg = b;
    }
    
    public int perimetre() {
        return 2 * (lon + larg);
    }

    public int surface() {
        return (lon * larg);
    }

    public void affiche() {
        System.out.println("La longueur est : " + lon);
        System.out.println("La largeur est : " + larg);
    }
}

public class Main {
    public static void main(String[] args) {
        Rectangle R;
        R = new Rectangle();
        R.initialise(10, 5);
        R.affiche();
        System.out.println("Le périmètre est "+R.perimetre());
        System.out.println("La surface est "+R.surface());
    }
    
}