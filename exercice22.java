import java.util.Scanner;
public class exercice22 {
    /* Réécrire le programme précédent, mais cette fois-ci on ne connaît pas d’avance combien 
    l’utilisateur souhaite saisir de nombres. La saisie des nombres s’arrête lorsque l’utilisateur entre 
    un zéro.   */

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int nombre = 1, max = 0, position = 0;
        while (nombre != 0) {

            System.out.print("Saissez un chiffre (0 pour arreter la saisie) : ");
            nombre = input.nextInt();

            if (nombre > max) {
                max = nombre;
                position++;
            }
        }
        System.out.println("Le plus grand etait : "+max);
        System.out.println("Le plus grand a ete saisie en  : "+position +"e position");


        input.close();
    }
}
