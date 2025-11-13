import java.util.Scanner;

public class exercice1 {
    public static void main (String [] args)
    {
        Scanner input = new Scanner(System.in);
        int number1, number2, result;
        System.out.println("---------Exercice 1 Solution : ------------");
        System.out.print("Enter the first number : ");
        number1 = input.nextInt();
        System.out.print("Enter the second number : ");
        number2 = input.nextInt();

        result = number1 + number2;

        System.out.print("Result : "+ number1 + " + "+ number2 +" = "+ result);

        input.close();
    }
}

