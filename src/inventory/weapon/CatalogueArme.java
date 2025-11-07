package inventory.weapon;

public class CatalogueArme {
    private final TypeArme type;
    private final String nom;
    private final int prix;
    private final int puissance;

    public CatalogueArme(TypeArme type) {
        this.type = type;
        // Créer une instance temporaire pour obtenir les infos
        Arme prototype = ArmeFactory.creer(type);
        this.nom = prototype.getNom();
        this.prix = prototype.getPrix();
        this.puissance = prototype.getPower();
    }

    public TypeArme getType() {
        return type;
    }

    public String getNom() {
        return nom;
    }

    public int getPrix() {
        return prix;
    }

    public int getPuissance() {
        return puissance;
    }

    public Arme creerArme() {
        return ArmeFactory.creer(type);
    }

    @Override
    public String toString() {
        return String.format("%s (Puissance: %d, Prix: %d gold)", nom, puissance, prix);
    }
}
