package character.player;

public enum Caste {
    SORCIER("Sorcier"),
    ELFE("Elfe"),
    GUERRIER("Guerrier"),
    VOLEUR("Voleur");

    private final String nom;

    Caste(String nom) {
        this.nom = nom;
    }

    public String getNom() {
        return nom;
    }
}
