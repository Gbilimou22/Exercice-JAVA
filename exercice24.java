import java.util.Scanner;
/* Ecrire un programme qui permet à l’utilisateur de saisir une suite caractère se terminant par ‘*’, 
et qui affiche à la fin le nombre d’apparition de la lettre ‘A’ ou ‘a’.  */

public class exercice24 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        char caractere;
        int cpt=0;

        System.out.println("Entrer un caraxtère ('*' pour sortir) : ");
        caractere = input.next().charAt(0);
        
        while(caractere != '*') {
            
            if (caractere == 'A' || caractere == 'a') {
                cpt++;
            }
            caractere = input.next().charAt(0);
        }
        System.out.println("Le nombre d'apparition de la lettre 'A'  saisi =  "+cpt);
        input.close();

    }    
}
