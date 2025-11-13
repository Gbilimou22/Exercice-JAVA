import java.util.Scanner;
public class exercice17 {
    // Ecrire un programme qui demande un nombre de départ, et qui ensuite affiche les dix nombres suivants. Par exemple, si l'utilisateur entre le nombre 17, le programme affichera les nombres de 18 à 27 en utilisant l’instruction while.
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int nombre;
        
        System.out.print("Entrer un nombre : ");
        nombre = input.nextInt();
        int stop = nombre;
        
        while (nombre <= stop+10) {
            nombre++;
            System.out.println("\n " + nombre);
        }


        input.close();
    }
}
