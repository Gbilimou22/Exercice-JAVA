import java.util.Scanner;

class Bank {
    private String nom;
    private double solde = 0.0;
    private int NumeroCompte;

    Scanner input = new Scanner(System.in); 
    
    //Methode pour initialiser les Attributs de la banque 
    void initialiser() {
        /* nom = name;
        
        NumeroCompte = NumCompte; solde = sold;*/

        System.out.print("Entrez le nom complet du client : ");
        nom = input.nextLine();
        System.out.print("Attribuez un numéro de compte : ");
        NumeroCompte = input.nextInt();
        
         if(solde < 5000)
        {
            System.out.print("Effectuez le premier dépôt de 5.000F du client (obligatoire) : ");
            solde = input.nextDouble();
            if (solde > 5000) {
                System.out.println("Premier dépôt effectué avec succès ! \nClient enregistré avec succès ! ");
            } 
        }

    }
    
    void depot() {
        double newDepot; int nCompte;
        System.out.print("Entrez le numéro du compte : ");
        nCompte = input.nextInt();
        if (NumeroCompte == nCompte) {
            System.out.print("Entrez le montant a deposé : ");
            newDepot = input.nextDouble();
            System.out.println("Dépot de " +newDepot +"F effectué avec succès ! ");
            solde += newDepot; 
        } else {
            System.out.println("Dépot impossible ... \n Numéro de compte "+ nCompte+ " introuvable !");
        }
        
    }
/*     
void retrait(double retrai) {
    //double retrai;
    while (retrai <= solde) {
        System.out.print("Entrez le montant a retité : ");
        retrai = input.nextDouble();
        System.out.println("Retrait effectué avec succès !");
        System.out.println("Dépot de " +retrai +"F effectué avec succès ! ");
        solde -= retrai;
    } else {
        System.out.println("Retrait impossible ...\n > Votre solde est insuffisant !"); 
    }
} */
        
void retrait(double retrai) {
    int nCompte;
    System.out.print("Entrez le numéro du compte : ");
    nCompte = input.nextInt();

    if (NumeroCompte != nCompte) {
        System.out.println("Retrait impossible ... \n Numéro de compte " + nCompte + " introuvable !");
        return;
    }

    System.out.print("Entrez le montant à retirer : ");
    retrai = input.nextDouble();

    if (retrai <= 0) {
        System.out.println("Le montant doit être supérieur à 0 !");
        return;
    }

    if (retrai > solde) {
        System.out.println("Retrait impossible ...\n > Votre solde est insuffisant !");
    } else {
        solde -= retrai;
        System.out.println("Retrait de " + retrai + "F effectué avec succès !");
        System.out.println("Nouveau solde : " + solde + "F");
    }
}



    void afficher() {
        System.out.println("======= Infos ====== ");
        System.out.println("Nom du client : " + nom);
        System.out.println("Numéro du compte client : " + NumeroCompte);
        System.out.println("Solde : " + solde +"F");
        //input.close();
    }
    
}


public class Banque {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Bank banque = new Bank();

        int choix;

        while (true) {
            System.out.println("===== MENU ======");
            System.out.println("1- Enregistrer un client");
            System.out.println("2- Afficher un client");
            System.out.println("3- Effectuer un dépôt");
            System.out.println("4- Effectuer un retrait");
            System.out.println("0- Pour quitter");

            System.out.print("Votre choix : ");
            choix = input.nextInt();

            switch (choix) {
                case 1:
                    banque.initialiser();
                    break;

                case 2:
                    banque.afficher();
                    break;

                case 3:
                    banque.depot();
                    break;

                case 4:
                    banque.retrait(0);
                    break;

                case 0:
                    System.out.println("Programme terminé. Merci !");
                    input.close(); // 🔥 On ferme ici, une seule fois
                    return; // quitte proprement le programme

                default:
                    System.out.println("Choix invalide ...");
                    break;
            }
        }
    }
}