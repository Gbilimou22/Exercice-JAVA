import java.util.Scanner;
/*Ecrire un programme qui demande successivement 20 nombres à l’utilisateur, et qui lui dise 
ensuite quel était le plus grand parmi ces 20 nombres. Modifiez ensuite le programme pour que 
le programme affiche de surcroît en quelle position avait été saisie ce nombre. */
public class exercice21 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int nombre, max= 0;
        
        for (int i = 0; i < 20; ++i) {
            System.out.print("Saissez un chiffre : ");
            nombre = input.nextInt();
            if (nombre > max) {
                max = nombre;
            }
        }

        System.out.println("Le plus grand etait : "+max); 

        input.close();
    }
}
