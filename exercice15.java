import java.util.Scanner;
import java.util.Locale;

public class exercice15{
    public static void main(String[] args) {
        //Ecrire un programme qui demande à l’utilisateur un nombre compris entre 1 et 3 jusqu’à ce que la réponse convienne. 

        double nombre = 0.0;
        Scanner input = new Scanner(System.in);
        input.useLocale(Locale.US);

        System.out.println("Entrer un nombre : ");
        nombre = input.nextDouble();

        while (nombre >= 1 && nombre <= 3) {
            System.out.println("Le nombre : " + nombre + " est compris entre 1 et 3");
        }
        System.out.println("Le nombre : " + nombre + " n'est compris entre 1 et 3");

        input.close();
    }
}