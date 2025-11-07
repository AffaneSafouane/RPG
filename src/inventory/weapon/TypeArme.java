package inventory.weapon;

public enum TypeArme {
    DAGUE("Dague"),
    EPEE_COURTE("Épée courte"),
    ARC("Arc"),
    EPEE_LONGUE("Épée longue"),
    HACHE("Hache de guerre"),
    ARC_ELFIQUE("Arc elfique"),
    EPEE_LEGENDAIRE("Excalibur");

    private final String nom;

    TypeArme(String nom) {
        this.nom = nom;
    }

    public String getNom() {
        return nom;
    }
}
