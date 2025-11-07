package inventory.potion;

public enum TypePotion {
    PETITE("Petite potion"),
    MOYENNE("Potion moyenne"),
    GRANDE("Grande potion"),
    MEGA("Méga potion");

    private final String nom;

    TypePotion(String nom) {
        this.nom = nom;
    }

    public String getNom() {
        return nom;
    }
}
