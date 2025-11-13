
import java.util.Scanner;
public class exercice20 {
    //Ecrire un programme qui demande un nombre de départ, et qui calcule sa factorielle. 
    //NB : la factorielle de 8, notée 8 ! vaut 1 x 2 x 3 x 4 x 5 x 6 x 7 x 8. 
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int nombre, resultat = 1;

        System.out.print("Saisir un chiffre : ");
        nombre = input.nextInt();

        for (int i = 1; i <= nombre; ++i) {
            resultat *= i;
        }

        System.out.println("Resultat : " + resultat);
        input.close();
            
    }
}