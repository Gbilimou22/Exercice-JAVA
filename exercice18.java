import java.util.Scanner;

/* Ecrire un programme qui demande un nombre de départ, et qui ensuite écrit la table de 
    multiplication de ce nombre, présentée comme suit (cas où l'utilisateur entre le nombre 7) : 
    Table de 7 :  
        7 x 1 = 7  
        7 x 2 = 14  
        7 x 3 = 21   
        …   
        7 x 10 = 70 */

public class exercice18 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int nombre;
        int resultat;

        System.out.print("Entrer un nimbre : ");
        nombre = input.nextInt();
        System.out.println("Table de Multiplication par  : " + nombre);

        for (int i = 1; i <= 10; ++i) {
            resultat = nombre * i;

            System.out.println(nombre + " x " + i + " = " + resultat);
        }
        input.close();
    }    
}
