import java.util.Scanner;
   
public class exercice16 {
    //Ecrire un programme qui demande un nombre compris entre 10 et 20, jusqu’à ce que la réponse convienne. En cas de réponse supérieure à 20, on fera apparaître un message : « Plus petit ! », et inversement, « Plus grand ! » si le nombre est inférieur à 10.
    public static void main(String[] args) {
        int nombre = 0;
        Scanner input = new Scanner(System.in);
        System.out.print("Entrer un nombre : ");
        nombre = input.nextInt();

        while (nombre >= 10 || nombre <= 20) {
            if (nombre > 20) {
                System.out.println("Plus petit !");
            } else {
                System.out.println("Plus Grand !");
            }
            break;
        }
        input.close();
    }
}
