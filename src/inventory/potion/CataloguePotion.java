package inventory.potion;

public class CataloguePotion {
    private final TypePotion type;
    private final String nom;
    private final int prix;
    private final int soin;

    public CataloguePotion(TypePotion type) {
        this.type = type;
        // instance temporaire pour obtenir les infos
        Potion prototype = PotionFactory.creer(type);
        this.nom = prototype.getNom();
        this.prix = prototype.getPrix();
        this.soin = prototype.getSoin();
    }

    public TypePotion getType() {
        return type;
    }

    public String getNom() {
        return nom;
    }

    public int getPrix() {
        return prix;
    }

    public int getSoin() {
        return soin;
    }

    public Potion creerPotion() {
        return PotionFactory.creer(type);
    }

    @Override
    public String toString() {
        return String.format("%s (Soin: %d PV, Prix: %d gold)", nom, soin, prix);
    }
}
