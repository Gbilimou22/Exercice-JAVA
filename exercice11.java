import java.util.Scanner;

public class exercice11 {
    public static void main(String[] args)
    {
        //Ecrire un programme Java qui demande à l’utilisateur de saisir une suite de nombre entier terminé par -1. Le programme calcul et affiche la somme des nombres pairs et le produit des nombres impairs de cette :   
        //  En utilisant la boucle while   

        Scanner input = new Scanner(System.in);
        
        int nombre;
        int sommePairs = 0;
        int produitImpairs = 1;
        System.out.println("Entrer un nombre (-1 pour arreter la saisie) : ");
        nombre = input.nextInt();

        while (nombre != -1) {

            if (nombre % 2 == 0) {
                sommePairs += nombre;
            } else {
                produitImpairs *= nombre;
            }
            System.out.println("Entrer un nombre (-1 pour arreter la saisie) : ");
            nombre = input.nextInt();

        }
        System.out.println("La somme des nombres pairs = " +sommePairs);
        System.out.println("Le produit des nombres impairs = " +produitImpairs);
        

          input.close();    
    }
}
