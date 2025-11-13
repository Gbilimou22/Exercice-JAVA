import java.util.Scanner;
/* Un magasin de reprographie facture 2 F les dix premières photocopies, 1.50 F les vingt suivantes 
et 1 F au-delà. Ecrivez un programme qui demande à l’utilisateur le nombre de photocopies 
effectuées puis affiche le montant correspondant. */

public class exercice12{
    public static void main(String[] args) {
        double prix;
        int nombreCopie;
        Scanner input = new Scanner(System.in);

        System.out.println("-------REPROGRAPHIE : --------");
        System.out.print("Entrer le nombre de copie à faire : ");
        nombreCopie = input.nextInt();

        if (nombreCopie <= 10){
            prix = nombreCopie * 2;
        }
        else if (nombreCopie >= 20) {
            prix = nombreCopie * 1.50;
        }
        else {
            prix = 10 * 2 + 20 * (nombreCopie - 30); 
        }

        System.out.println("Nombre de copies : "+nombreCopie );
        System.out.println("Prix  : "+prix +"F");

        input.close();
    }
}