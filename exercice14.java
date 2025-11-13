import java.util.Scanner;

public class exercice14 {
    //Ecrire un programme permettant de fournir les trois coefficients d’une équation du second degré ensuite calcul et affiche les racines réelles si elles existent.
    public static void main(String [] args)
    {
        Scanner input = new Scanner(System.in);

        double a, b, c, x, x1, x2, delta;

        //saisie des coefficients
        System.out.print("Entrer a : ");
        a = input.nextDouble();
        
        System.out.print("Entrer b : ");
        b = input.nextDouble();

        System.out.print("Entrer c : ");
        c = input.nextDouble();
        
        //Calcul du discriminant DELTA
        delta = b * b - 4 * a * c;

        System.out.println("Discriminant DELTA = " + delta);
        
        if (delta > 0) {
            x1 = (-b + Math.sqrt(delta)) / 2 * a;
            x2 = (-b - Math.sqrt(delta)) / 2 * a;
            System.out.println("Deux racines réelles : ");
            System.out.println("x1 = "+x1);
            System.out.println("x2 = "+x2);
        }else if (delta == 0) {
            x = -b / (2 * a);
             System.out.println("Une seule racine réelle : ");
            System.out.println("x = "+x);
        } else {
             System.out.println("pas de  racines réelles");
        }


        input.close();
    }
}
