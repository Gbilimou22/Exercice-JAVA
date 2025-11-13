import java.util.Scanner;

public class exercice8 {
    public static void main (String [] args)
    {
        int number1, number2, minimum;

        Scanner input = new Scanner(System.in);
        System.out.print("-----------MINIMUM:-------- ");
        System.out.print("Enter a number : ");
        number1 = input.nextInt();
        System.out.print("Enter a number : ");
        number2 = input.nextInt();
        
        if(number1 < number2)
        {
            minimum = number1;
        }else{
            minimum = number2;
        }
        System.out.println("The Minimum is : " +minimum);

        input.close();

    }
}
