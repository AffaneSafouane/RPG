package inventory.potion;

import character.player.Joueur;

public abstract class Potion {
    protected String nom;
    protected int soin;
    protected int prix;

    public Potion(String nom, int soin, int prix) {
        this.nom = nom;
        this.soin = soin;
        this.prix = prix;
    }

    public String getNom() { return nom; }
    public int getSoin() { return soin; }
    public int getPrix() { return prix; }

    // Méthode pour permettre des effets spéciaux dans les sous-classes
    public void appliquerEffet(Joueur joueur) {
        joueur.soigner(soin);
    }
}
