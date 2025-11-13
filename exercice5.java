import java.util.Scanner;

public class exercice5 {    
    public static void main (String [] args)
    {
        System.out.println("-------REMAINS DIVISION : --------");
        Scanner input = new Scanner(System.in);

        int number1, number2; double result;

        System.out.print("Enter a number : ");
        number1 = input.nextInt();
        System.out.print("Enter a number : ");
        number2 = input.nextInt();
        
        result =  number1 % number2;

        System.out.print("Result : "+ number1 + "%" + number2 + " = " + result);
        input.close();
    }
}
