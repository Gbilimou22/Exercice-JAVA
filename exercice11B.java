import java.util.Scanner;

public class exercice11B {
    public static void main(String[] args)
    {
        //Ecrire un programme Java qui demande à l’utilisateur de saisir une suite de nombre entier terminé par -1. Le programme calcul et affiche la somme des nombres pairs et le produit des nombres impairs de cette :     
        //  En utilisant la boucle for sans condition  

        Scanner input = new Scanner(System.in);
        
        int nombre;
        int sommePairs = 0;
        int produitImpairs = 1;
        
        for (;;) {

            System.out.println("Entrer un nombre (-1 pour arreter la saisie) : ");
            nombre = input.nextInt();

            if (nombre == -1) {
                break;
            }

            if (nombre % 2 == 0) {
                sommePairs += nombre;
            } else {
                produitImpairs *= nombre;
            }

        }
        input.close();
        
        System.out.println("La somme des nombres pairs = " +sommePairs);
        System.out.println("Le produit des nombres impairs = " +produitImpairs);
    }
}
