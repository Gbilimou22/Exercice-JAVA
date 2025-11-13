import java.util.Scanner;
/* Enoncé : Ecrire un programme Java qui demande à l’utilisateur de saisir deux entiers. Calcul et 
affiche le minimum de ces deux entiers :  
// En utilisant une alternative  
 En utilisant l’opérateur d’expression conditionnel 
 *  
 */
public class exo3 {
    public static void main (String [] args)
    {
        Scanner input = new Scanner(System.in);
        int number1, number2, minimum;

        System.out.println("--------MINIMUM----------");
        System.out.print("Enter a number :  ");
        number1 = input.nextInt(); 
        System.out.print("Enter a number :  ");
        number2 = input.nextInt();    
        
        if(number1 < number2)
        {
            minimum = number1;
            System.out.println("The minimum is : "+minimum);
        }else if (number2 < number1)
        {
            minimum = number2;
            System.out.println("The minimum is : "+minimum);
        }else {
            System.out.println("Equality");
        }

        input.close();
    }
}
