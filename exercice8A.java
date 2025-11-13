import java.util.Scanner;

public class exercice8A {
    public static void main (String [] args)
    {
        int number1, number2, minimum;

        Scanner input = new Scanner(System.in);
        System.out.print("---------MINIMUM WITH ALTERNATIVE :-------- ");
        System.out.print("Enter a number : ");
        number1 = input.nextInt();
        System.out.print("Enter a number : ");
        number2 = input.nextInt();
        
        minimum = (number1 < number2 ? number1 : number2);

        System.out.println("The Minimum is : " +minimum);

        input.close();

    }
}
