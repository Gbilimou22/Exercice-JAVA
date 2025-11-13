import java.util.Scanner;


public class firstStep {
    public static void main (String args[]){
        //Création d'un objet pour lire les informations saisie au clavier 
       Scanner input = new Scanner(System.in);
       //String name;
       int number1 = 6;
       int number2 = 21;
       int result ;
       System.out.println("Evening ma brudoskis that's my first program in JAVA !"); 

       /* System.out.print("Enter your name please : "); //Demande à l'utilisateur de chaisir son nom
       name = input.nextLine();  // Leture du nom saisi par 
       System.out.println("Your name is : "+ name); */
       System.out.println("--------ADDITION----------: ");
       System.out.print("Enter the first number : ");
        number1 = input.nextInt();
        System.out.print("Enter the second number : ");
        number2 = input.nextInt();
        result = number1 + number2;
       System.out.println("The result of : " + number1 +" + "+ number2 +" = "  + result);
       
       System.out.println("--------SUBSTRACTION----------: ");
        result = number1 - number2;
       System.out.println("The result of : " + number1 +" - "+ number2 +" = "  + result);

       
       System.out.println("--------MULTIPLICATION----------: ");
        result = number1 * number2;
       System.out.println("The result of : " + number1 +" x "+ number2 +" = "  + result);

       
       System.out.println("--------ENTIRE DIVISION----------: ");
        result = number1 / number2;
       System.out.println("The result of : " + number1 +" / "+ number2 +" = "  + result);

       
       System.out.println("--------REAL DIVISION----------: ");
        result = number1 / number2;
       System.out.println("The result of : " + number1 +" / "+ number2 +" = "  + result);

       System.out.println("--------REMAINS OF DIVISION----------: ");
        double result1 = (double) number1 / number2;
        System.out.println("The result of : " + number1 +" / "+ number2 +" = "  + result1);

        System.out.println("--------SQUARE ROOT----------: ");
        System.out.print("Enter a number : ");
        number1 = input.nextInt();
        result = number1 * number1;
       System.out.println("The square of : " + number1 +" is "  + result);
       //Fermeture de l'input 
       input.close();
    } 
} 


//Fonction qui permet de faire la somme de 2 entier 
