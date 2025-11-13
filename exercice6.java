import java.util.Scanner;

public class exercice6 {
    public static void main (String [] args)
    {
        int number, result = 0;

        Scanner input = new Scanner(System.in);

        System.out.println("--------- SQUARE : ------------ ");
        System.out.print("Enter a number : ");
        number = input.nextInt();

        result = number * number; 

        System.out.println("Square of : " + number + " is : " + result);
        
        input.close();
    }    
}
