import java.util.Scanner;

public class exercice9 {
    public static void main (String [] args)
    {
        int number1, number2, number3, minimum;

        Scanner input = new Scanner(System.in);

        System.out.print("-----------MINIMUM:-------- ");
        System.out.print("Enter a number : ");
        number1 = input.nextInt();
        System.out.print("Enter a number : ");
        number2 = input.nextInt();
        System.out.print("Enter a number : ");
        number3 = input.nextInt();
        
        if(number1 < number2 && number1 < number3)
        {
            minimum = number1;
        }else if(number2 < number3) {
            minimum = number2;
        }else{
            minimum = number3;
        }

        System.out.println("The Minimum is : " +minimum);

        input.close();

    }
}
