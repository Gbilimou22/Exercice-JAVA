import java.util.Scanner;

/* Enoncé : 
 * Ecrire un programme Java qui demande à l’utilisateur de saisir une quantité Q d’un produit 
P dont le prix unitaire est fixé à 500 F. le programme calcul et affiche le montant hors taxe. 
Si la quantité commandée est supérieur à 100 une remise de 2% est accordée sur le 
montant hors taxe. 
 */
public class exo1 {
    public static void main(String [] args)
    {
        Scanner input = new Scanner(System.in);
        int quantity; double unitPrice = 500.0, taxAmount, discount; 

        System.out.println("------- TAX AMOUNT --------");
        System.out.print("Enter the quantity : ");
        quantity = input.nextInt();

        taxAmount = quantity * unitPrice;
        if(quantity > 100)
        {
            discount = taxAmount * 0.02;
            taxAmount = taxAmount - discount;
            System.out.println("We've maked a discount of 2% !"); 
        }
        System.out.println("Amount to pay is : "+taxAmount +"F"); 

        input.close();
    }
    
}
