import java.util.Scanner;
//Ecrire un programme permettant d’afficher le nom du jour en introduisant le numéro du jour. 

public class exercice13 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        int numeroJour;

        System.out.print("Entrer un numéro entre (1-7) : ");
        numeroJour = input.nextInt();

        switch (numeroJour) {
            case 1:
                System.out.println("Le numéro : "+numeroJour + " correspond à Lundi");
                break;
            case 2:
                System.out.println("Le numéro : "+numeroJour + " correspond à Mardi");
                break;
            case 3:
                System.out.println("Le numéro : "+numeroJour + " correspond à Mercredi");
                break;
            case 4:
                System.out.println("Le numéro : "+numeroJour + " correspond à Jeudi");
                break;
            case 5:
                System.out.println("Le numéro : "+numeroJour + " correspond à Vendredi");
                break;
            case 6:
                System.out.println("Le numéro : "+numeroJour + " correspond à Samedi");
                break;
            case 7:
                System.out.println("Le numéro : "+numeroJour + " correspond à Dimanche");
                break;

            default:
                System.out.println("Le numéro : "+numeroJour + " ne correspond à aucun jour de la semaine !");
                break;
        }
        input.close();
    }
}
