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
            choix = lireEntier(clavier, "Votre choix : ");

            if (choix == 1) {
                System.out.print("Nom de la matiere : ");
                String nom = clavier.nextLine();

                double note = lireNombre(clavier, "Note sur 20 : ");
                while (note < 0 || note > 20) {
                    System.out.println("La note doit etre entre 0 et 20.");
                    note = lireNombre(clavier, "Note sur 20 : ");
                }

                int coefficient = lireEntier(clavier, "Coefficient : ");
                while (coefficient <= 0) {
                    System.out.println("Le coefficient doit etre positif.");
                    coefficient = lireEntier(clavier, "Coefficient : ");
                }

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

    // Redemande la saisie tant que ce n'est pas un nombre entier
    private static int lireEntier(Scanner clavier, String message) {
        while (true) {
            System.out.print(message);
            try {
                return Integer.parseInt(clavier.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Veuillez saisir un nombre entier.");
            }
        }
    }

    // Accepte 12.5 comme 12,5
    private static double lireNombre(Scanner clavier, String message) {
        while (true) {
            System.out.print(message);
            try {
                return Double.parseDouble(clavier.nextLine().trim().replace(',', '.'));
            } catch (NumberFormatException e) {
                System.out.println("Veuillez saisir un nombre.");
            }
        }
    }
}
