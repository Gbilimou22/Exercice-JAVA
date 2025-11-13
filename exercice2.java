import java.util.Scanner; //Importation de l'outil scanner 

public class exercice2 {
    public static void main(String [] args)
    {
        Scanner input = new Scanner(System.in); //Création d'un objet input pour la saisie des infos au clavier.

        int number1, number2, result; //Déclaration des variables.

        System.out.println("---------TWO NUMBER'S PRODUCE : ----------- ");
        System.out.print("Enter a number : ");
        number1 = input.nextInt();
        System.out.print("Enter a number : ");
        number2 = input.nextInt();
        //Multiplication
        result = number1 * number2;

        System.out.println("Result : " +number1 + " x " +number2+" = " + result);

        input.close();

    }
}
