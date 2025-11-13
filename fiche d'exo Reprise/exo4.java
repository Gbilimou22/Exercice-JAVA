import java.util.Scanner;

public class exo4 {
    public static void main(String [] args)
    {
        Scanner input = new Scanner(System.in);
        int number1, number2;  int number3, minimum;

        System.out.println("---------MINIMUM WITH 3 ENTIRE ---------");
        System.out.print("Put an entire : ");
        number1 = input.nextInt();
        System.out.print("Put an entire : ");
        number2 = input.nextInt();
        System.out.print("Put an entire : ");
        number3 = input.nextInt();

        if(number1 < number2 && number1 < number3)
        {
            minimum = number1;
        }else if(number2 < number3 && number2 < number1)
        {
            minimum = number2;
        } 
        else{
            minimum = number3;
        }

        System.out.println("The minimum is : "+minimum);

        input.close();


    }    
}
