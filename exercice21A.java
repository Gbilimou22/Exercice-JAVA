import java.util.Scanner;

public class exercice21A {
    /*Ecrire un programme qui demande successivement 20 nombres à l’utilisateur, et qui lui dise 
    ensuite quel était le plus grand parmi ces 20 nombres. Modifiez ensuite le programme pour que 
    le programme affiche de surcroît en quelle position avait été saisie ce nombre. */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int nombre, max= 0, position = 0;
        
        for (int i = 0; i < 20; ++i) {
            System.out.print("Saissez un chiffre : ");
            nombre = input.nextInt();
            if (nombre > max) {
                max = nombre;
                position = i;
            }
        }

        System.out.println("Le plus grand etait : "+max); 
        System.out.println("Le plus grand a ete saisi en : "+position +"e position."); 

        input.close();
    }
}
