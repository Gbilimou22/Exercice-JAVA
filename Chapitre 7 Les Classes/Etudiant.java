/* 2️⃣ Crée une classe Etudiant avec :

nom, note1, note2

méthode moyenne

méthode afficher */

class Etudiants {
    //Attributs de la classe Etudiant 
    private String nom;
    private double note1;
    private double note2;

    //Méthodes de la classe Etudiant
    public void initialiser(String name, double not1, double not2) {
        nom = name;
        note1 = not1;
        note2 = not2;
    }

    public double moyenne() {
        return (note1 + note2) / 2;
    }

    //Affichage des informations de l'étudiant
    public void afficher() {
        System.out.println("Informations de l'étudiant : ");
        System.out.println("Nom de l'étudiant : "+nom);
        System.out.println("Note 1 de l'étudiant : "+note1);
        System.out.println("Note 2 de l'étudiant : "+note2);
        System.out.println("Moyenne de l'étudiant : " + moyenne());
        
        // Afficher une mention selon la moyenne
        if (moyenne() >= 16) {
            System.out.println("Mention : Très Bien ");
        } else if (moyenne() >= 14) {
            System.out.println("Mention : Bien ");
        } else if (moyenne() >= 10) {
            System.out.println("Mention : Passable ");
        } else {
            System.out.println("Mention : Insuffisant ");
        }
    }
}
public class Etudiant {
    public static void main(String[] args) {
        //Création d'un objet Etudiant

        Etudiants Etu = new Etudiants();

        //Initialisation de l'Etudiant

        Etu.initialiser("Joseph", 19, 17);

        //Affichage des informations de l'étudiant
        
        Etu.afficher();
       
    }
}
