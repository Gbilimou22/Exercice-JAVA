/* 🔹Exercices d’entraînement

1️⃣ Crée une classe Cercle avec :

un attribut rayon

une méthode initialiser

une méthode surface

une méthode afficher 

2️⃣ Crée une classe Rectangle avec :

Attributs longueur, largeur

Méthodes initialiser(), surface(), afficher()

3️⃣ Programme principal :

Crée un rectangle, initialise-le, et affiche sa surface.
*/

class Cercle {
    // Attributs de la classe cercle
    private double rayon;

    // Méthode pour initialiser le rayon du cercle
    public void initialiser(double r) {
        rayon = r;
    }

    // Méthode pour calculer la surface du cercle
    public double surface() {
        return Math.PI * rayon * rayon;
    }

    public double perimetre() {
        return 2 * Math.PI * rayon;
    }

    // Méthode pour afficher les informations du cercle
    public void afficher() {
        System.out.println("Le rayon du cercle est : " + rayon);
        System.out.println("La surface du cercle est : " + surface());
        System.out.println("Le périmètre du cercle est : " + perimetre());
        System.out.println();
    }
}

class Rectangle {
    //Définitions des attributs 
    private int longueur;
    private int largeur;


    //Définition des Méthodes 
    public void initialiser(int L, int l) {
        longueur = L;
        largeur = l;
    }

    public int surface() {
        return longueur * largeur;
    }
    public int perimetre() {
        return 2 * (longueur + largeur);
    }

    public void afficher() {
        System.out.println("La longueur du rectangle est : " + longueur);
        System.out.println("La largeur du rectangle est : " + largeur);
        System.out.println("Le périmètre du rectangle est : " + perimetre());
        System.out.println("La surface du rectangle est : " + surface());
        System.out.println();
    }

}

public class TestFormes {
    public static void main(String[] args) {

     
        Cercle C;
        C = new Cercle();
        C.initialiser(7);
        C.afficher();

        Rectangle R;
        R = new Rectangle();
        R.initialiser(10, 5);
        R.afficher();

        System.out.println("La surface du cercle est : " + C.surface());
        System.out.println("La surface du rectangle est : " + R.surface());       

    }
}
