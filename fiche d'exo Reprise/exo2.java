import java.util.Scanner;

/* Enoncé : 
    * Ecrire un programme Java qui demande à l’utilisateur de saisir deux entiers. Calcul et 
    affiche le minimum de ces deux entiers :  
     En utilisant une alternative  
     En utilisant l’opérateur d’expression conditionnel 
 */

public class exo2 {
    public static void main (String [] args)
    {
        Scanner input = new Scanner(System.in);

        System.out.println("-------MINIMUM ------------");
        int number1, number2;
        System.out.print("Enter a number : ");
        number1 = input.nextInt();
        System.out.print("Enter a number : ");
        number2 = input.nextInt();

        int minimum = number1 < number2 ? number1 : number2;

        System.out.println("The Minimum is : "+minimum);
        input.close();
        
    }
    
}
