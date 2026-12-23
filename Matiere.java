public class Matiere {

    private String nom;
    private double note;
    private int coefficient;

    public Matiere(String nom, double note, int coefficient) {
        this.nom = nom;
        this.note = note;
        this.coefficient = coefficient;
    }

    public double getNote() {
        return note;
    }

    public int getCoefficient() {
        return coefficient;
    }

    public String toString() {
        return nom + " : " + note + "/20 (coefficient " + coefficient + ")";
    }
}
