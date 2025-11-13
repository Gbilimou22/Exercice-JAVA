import java.util.Scanner;
/*  Lire la suite des prix (en F entiers et terminée par zéro) des achats d’un client. Calculer la somme 
qu’il doit, lire la somme qu’il paye, et simuler la remise de la monnaie en affichant les textes "10 
F", "5 F" et "1 F" autant de fois qu’il y a de coupures de chaque sorte à rendre */

public class exercice23 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int monnaie1, monnaie5, monnaie10, total = 0, prix, paye, monnaieRendue;
        
        System.out.print("Ssisir les prix : ");
        prix = input.nextInt();

        while (prix != 0) {
            total += prix;
            prix = input.nextInt();
        }

        System.out.println("Le Montant a payee est : " + total + " F");
        
        //Affichage du montant a paye par le client 

        System.out.println("Entrer la somme paye par client : ");
        paye = input.nextInt();

        //Calcul de la monaie a rendre : 
        monnaieRendue = paye - total;

        if (monnaieRendue < 0){
            System.out.println("Montant insuffisant !");
        } else if (monnaieRendue == 0){
            System.out.println("Pas de monaie a rendre !");
        } else {
            System.out.println("Monaie a rendre : " + monnaieRendue + " F");
        }
        
        monnaie10 = monnaieRendue / 10;
        monnaieRendue %= 10;

        monnaie5 = monnaieRendue / 5;
        monnaieRendue %= 5;

        monnaie1 = monnaieRendue;

        //Affichage des coupures 

        for (int i = 0; i < monnaie10; i++) {
            System.out.println(" 10 F");
        }
        for (int i = 0; i < monnaie5; i++) {
            System.out.println(" 5 F");
        }
        for (int i = 0; i < monnaie1; i++) {
            System.out.println(" 1 F");
        }

        input.close();
    }    
}
