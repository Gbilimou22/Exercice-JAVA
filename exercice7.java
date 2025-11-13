import java.util.Scanner;

public class exercice7 {
    public static void main (String[] args)
    {
        Scanner input = new Scanner(System.in);

        int quantity ; double priceUnit = 500.0; double taxAmount; double discount;

        System.out.println("--------MANAGEMENT---------- : ");
        System.out.print("Enter the quantity : ");
        quantity = input.nextInt();

        taxAmount = quantity * priceUnit;

        if (quantity > 100)
        {
            discount = taxAmount * 0.02;
            taxAmount = taxAmount - discount;
            System.out.println("A discount of 2% have been set !");
        }

        System.out.println("The amount to pay is : " +taxAmount + " F");

        input.close();
    }
}
