import java.util.Scanner;

public class exercice17A {
    // Réécrire le programme précédent (exercice 17 dans mon cas ), en utilisant cette fois l'instruction for. 

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int nombre;
        System.out.print("Entrer un nombre : ");
        nombre = input.nextInt();

        int stop;
        
        for (int i = 1; i <= 10; i++) {
            stop = nombre + 1;
            System.out.print(stop +" ");
            nombre++;
        }
        input.close();
    }
}
