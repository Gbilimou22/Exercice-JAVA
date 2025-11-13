import java.util.Scanner;

public class exercice19 {
    /* Ecrire un programme qui demande un nombre de départ, et qui calcule la somme des entiers 
    jusqu’à ce nombre. Par exemple, si l’on entre 5, le programme doit calculer :  
    1+ 2 + 3 + 4 + 5 = 15. 
    On souhaite afficher uniquement le résultat, pas la décomposition du calcul.  */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int nombre , somme= 0;
        
        System.out.print("Donner un chiffre : ");
        nombre = input.nextInt();

        for (int i = 0; i <= nombre; ++i) {
            somme += i;
        }
        
        System.out.println("Resultat : " +somme);
        input.close();
    }
}
