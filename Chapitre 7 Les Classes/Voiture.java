class Car {
    private String marque;
    private double vitesse;

    // Méthode pour initialiser la voiture
    public void initialiser(String marqueVoiture, double vit) {
        marque = marqueVoiture;
        vitesse = vit;
    }

    // Méthode pour démarrer la voiture
    public void demarrer() {
        System.out.println();
        System.out.println(" La voiture démarre :");
        System.out.println("Vroum vroum vroum !");
    }

    // Méthode pour accélérer la voiture
    public void accelerer(double ajoutVitesse) {
        vitesse += ajoutVitesse;
        System.out.println(" La voiture accélère de " + ajoutVitesse + " km/h.");
    }

    // Méthode pour ralentir la voiture
    public void ralentir(double retraitVitesse) {
        if (vitesse - retraitVitesse < 0) {
            vitesse = 0;
        } else {
            vitesse -= retraitVitesse;
        }
        System.out.println(" La voiture ralentit de " + retraitVitesse + " km/h.");
    }

    // Méthode pour afficher les informations de la voiture
    public void afficher() {
        System.out.println();
        System.out.println("Informations de la voiture :");
        System.out.println("Marque : " + marque);
        System.out.println("Vitesse actuelle : " + vitesse + " km/h");
        System.out.println();
    }
}

public class Voiture {
    public static void main(String[] args) {
        // Création de l'objet voiture
        Car caisse = new Car();

        // Initialisation de la voiture
        caisse.initialiser("Mercedes", 0);

        // Démarrage
        caisse.demarrer();

        // Accélérations
        caisse.accelerer(30);
        caisse.accelerer(20);
        caisse.afficher();

        // Ralentir
        caisse.ralentir(40);
        caisse.afficher();
    }
}
