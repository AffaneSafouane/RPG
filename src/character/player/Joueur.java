package character.player;

import character.Personnage;
import inventory.weapon.Arme;
import inventory.Inventaire;

public class Joueur extends Personnage {
    protected int mana;
    protected int manaMax;
    protected int xp;
    protected int niveau;
    protected int argent;
    protected final Inventaire inventaire;
    protected final Caste caste;

    public Joueur(String nom, int pv, int attaque, int defense, int manaMax, Caste caste) {
        super(nom, pv, attaque, defense);
        this.manaMax = manaMax;
        this.mana = manaMax;
        this.xp = 0;
        this.niveau = 1;
        this.argent = 50;
        this.inventaire = new Inventaire();
        this.caste = caste;
    }

    public int getMana() {
        return mana;
    }

    public int getManaMax() {
        return manaMax;
    }

    public int getXp() {
        return xp;
    }

    public int getNiveau() {
        return niveau;
    }

    public int getArgent() {
        return argent;
    }

    public Inventaire getInventaire() {
        return inventaire;
    }

    public Caste getCaste() {
        return caste;
    }

    /**
     * Dépense de l'argent si le joueur en a assez
     * @return true si l'achat a réussi, false sinon
     */
    public boolean depenser(int montant) {
        if (argent >= montant) {
            argent -= montant;
            return true;
        }
        return false;
    }

    /**
     * Ajoute de l'argent au joueur
     */
    protected void gagnerArgent(int argentGagne) {
        this.argent += argentGagne;
    }

    /**
     * Donne des récompenses au joueur (XP et argent) après un combat
     */
    public void gagnerRecompense(int xpGagne, int argentGagne) {
        gagnerXp(xpGagne);
        gagnerArgent(argentGagne);
    }

    /**
     * Retourne l'XP nécessaire pour atteindre le prochain niveau
     */
    public int getXpProchainNiveau() {
        return niveau * 50;
    }

    /**
     * Ajoute de l'expérience et vérifie si le joueur monte de niveau
     */
    protected void gagnerXp(int xpGagne) {
        this.xp += xpGagne;

        // Vérifier si on peut monter de niveau (possiblement plusieurs fois)
        while (xp >= getXpProchainNiveau()) {
            monterNiveau();
        }
    }

    /**
     * Monte le joueur d'un niveau
     */
    protected void monterNiveau() {
        xp -= getXpProchainNiveau();
        niveau++;

        pointsDeVieMax += 10;
        pointsDeVie = pointsDeVieMax;
        attaque += 2;
        defense += 1;
        manaMax += 10;
        mana = manaMax;

        System.out.println("\n🎉 NIVEAU SUPÉRIEUR ! 🎉");
        System.out.println("Vous êtes maintenant niveau " + niveau + " !");
        System.out.println("PV max: +" + 10 + " | ATQ: +" + 2 + " | DEF: +" + 1 + " | Mana: +" + 10);
    }

    @Override
    public int calculerDegats() {
        Arme armeEquipee = inventaire.getArmeEquipee();
        int degatsBase = attaque;
        int degatsArme = armeEquipee != null ? armeEquipee.calculerDegats() : 0;

        return degatsBase + degatsArme;
    }

    /**
     * Utilise du mana pour une compétence
     */
    public void utiliserMana(int cout) {
        mana = Math.max(0, mana - cout);
    }

    /**
     * Régénère du mana
     */
    public void recupererMana(int montant) {
        mana = Math.min(manaMax, mana + montant);
    }

    /**
     * Vérifie si le joueur a assez de mana
     */
    public boolean aMana(int cout) {
        return mana >= cout;
    }
}