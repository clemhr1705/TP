import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner clavier = new Scanner(System.in);
        int choix;

        do {
            System.out.println();
            System.out.println("1. Ajouter une matiere");
            System.out.println("0. Quitter");
            System.out.print("Votre choix : ");
            choix = Integer.parseInt(clavier.nextLine());

            if (choix == 1) {
                System.out.print("Nom de la matiere : ");
                String nom = clavier.nextLine();
                System.out.print("Note sur 20 : ");
                double note = Double.parseDouble(clavier.nextLine());
                System.out.print("Coefficient : ");
                int coefficient = Integer.parseInt(clavier.nextLine());
                Matiere matiere = new Matiere(nom, note, coefficient);
                System.out.println("Matiere saisie : " + matiere);
            } else if (choix != 0) {
                System.out.println("Choix inconnu.");
            }
        } while (choix != 0);

        System.out.println("Au revoir !");
    }
}
