package inventory.weapon;

public abstract class Arme {
    protected String nom;
    protected int power;
    protected int prix;

    public Arme(String nom, int power, int prix) {
        this.nom = nom;
        this.power = power;
        this.prix = prix;
    }

    public String getNom() { return nom; }
    public int getPower() { return power; }
    public int getPrix() { return prix; }

    /**
     * Calcule les dégâts totaux de l'arme.
     * Par défaut, retourne simplement la puissance de base.
     * Les sous-classes peuvent override pour ajouter des effets spéciaux.
     */
    public int calculerDegats() {
        return power;
    }
}