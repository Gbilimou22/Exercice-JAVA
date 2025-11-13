/* Exercices d’entraînement :

Crée une classe Produit :

Attributs nom, prix

Méthode afficher()

Programme principal : créer plusieurs produits dans un tableau et les afficher */

class Produit {
    String nomProduit;
    double prixProduit;

    //Constructeur
    public Produit(String nom, double prix) {
        this.nomProduit = nom;
        this.prixProduit = prix;
    }

    //Méthode afficher
    public void afficher() {
        System.out.println("Nom du produit : " + nomProduit);
        System.out.println("Prix du produit : " + prixProduit + "F");
    }

}

public class Produits {
    public static void main(String[] args) {
        //Création de plusieurs produits dans un tableau 
        Produit[] produits = new Produit[3];
        produits[0] = new Produit("Boocking", 5000);
        produits[1] = new Produit("Pc", 150000);
        produits[2] = new Produit("clavier", 50000);

        //Affichage des produits
        for (Produit produit : produits) {
            produit.afficher();
            System.out.println("-------------------");
        }
    }
    
}
