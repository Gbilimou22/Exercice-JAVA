import java.util.Scanner;
/* Enoncé : Il s’agit d’un programme de facturation avec remise. Il lit en donnée un simple montant hors taxes et 
calcule le montant TTC correspondant (avec un taux de TVA constant de 18,6%). Il établit ensuite une 
remise dont le taux dépend de la valeur ainsi obtenue, à savoir :  
• 0 % pour un montant inférieur à 1000 F,  
• 1 % pour un montant supérieur ou égal à 1 000 F et inférieur à 2000 F,  
• 3 % pour un montant supérieur ou égal à 2 000 F et inférieur à 5000F,  
• 5 % pour un montant supérieur ou égal à 5 000 F. */
public class exercice10 {

    public static void main (String [] args){
        Scanner input = new Scanner(System.in);

        System.out.println("éèê");

        System.out.println("-------BILLING--------");
        double montantHT, TVA = 0.186, montantTTC, montantFinal,tauxRemise,remise;
        System.out.print("Entrer le montant hors taxe : ");
        montantHT = input.nextDouble();

        //calcul du montant TTC avec un TVA de 18,6%
        montantTTC = montantHT * (1 + TVA);

        //Determination du taux de Remise 
        if(montantTTC < 1000){
            tauxRemise = 0;
        }else if(montantTTC >= 1000 && montantTTC < 2000){
            tauxRemise = 0.1;
        }else if(montantTTC >= 2000 && montantTTC < 5000){
            tauxRemise = 0.3;
        }else{
            tauxRemise = 0.5;
        }

        // calcul de la remise 

        remise = montantTTC * tauxRemise; 
        montantFinal = montantTTC - tauxRemise;

        System.out.println("\n----------Facture------------ ");
        System.out.printf("Montant HT : %.2f F%n", montantHT);
        System.out.printf("Montant TTC (TVA 18.6%%) : %.2f F%n", montantTTC);
        System.out.printf("Taux de Remise appliqué : %.1f%%%n", tauxRemise);
        System.out.printf("Montant de la Remise : %.2f F%n", remise);
        System.out.printf("Montant final à payer : %.2f F%n", montantFinal);

        input.close();
    }
}