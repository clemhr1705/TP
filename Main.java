import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner clavier = new Scanner(System.in);
        ArrayList<Matiere> matieres = new ArrayList<>();
        int choix;

        do {
            System.out.println();
            System.out.println("1. Ajouter une matiere");
            System.out.println("2. Afficher les matieres");
            System.out.println("3. Calculer la moyenne");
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
                matieres.add(new Matiere(nom, note, coefficient));
                System.out.println("Matiere ajoutee.");
            } else if (choix == 2) {
                if (matieres.isEmpty()) {
                    System.out.println("Aucune matiere enregistree.");
                }
                for (Matiere m : matieres) {
                    System.out.println(m);
                }
            } else if (choix == 3) {
                if (matieres.isEmpty()) {
                    System.out.println("Aucune matiere enregistree.");
                } else {
                    System.out.println("Moyenne ponderee : " + calculerMoyenne(matieres) + "/20");
                }
            } else if (choix != 0) {
                System.out.println("Choix inconnu.");
            }
        } while (choix != 0);

        System.out.println("Au revoir !");
    }

    // Somme des (note x coefficient) divisee par la somme des coefficients
    private static double calculerMoyenne(ArrayList<Matiere> matieres) {
        double total = 0;
        int totalCoefficients = 0;
        for (Matiere m : matieres) {
            total += m.getNote() * m.getCoefficient();
            totalCoefficients += m.getCoefficient();
        }
        return total / totalCoefficients;
    }
}
