package character.monster;

import character.Personnage;
import game.Jeu;

public abstract class Monstre extends Personnage {
    protected int experienceDonnee;
    protected int argentDonne;
    protected String description;

    public Monstre(String nom, int pv, int attaque, int defense, int xp, int argent, String description) {
        super(nom, pv, attaque, defense);
        this.experienceDonnee = xp;
        this.argentDonne = argent;
        this.description = description;
    }

    public int getExperienceDonnee() { return experienceDonnee; }
    public int getArgentDonne() { return argentDonne; }
    public String getDescription() { return description; }

    public void setExperienceDonnee(int experienceDonnee) {
        this.experienceDonnee = experienceDonnee;
    }

    public void setArgentDonne(int argentDonne) {
        this.argentDonne = argentDonne;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public char getSymboleAffichage() {
        return 'M';
    }

    public void apresCombat(Jeu jeu) {}

    public void appliquerVariation(double facteur) {
        this.pointsDeVieMax = (int)(this.pointsDeVieMax * facteur);
        this.pointsDeVie = this.pointsDeVieMax;
        this.attaque = (int)(this.attaque * facteur);
        this.defense = (int)(this.defense * facteur);
        this.experienceDonnee = (int)(this.experienceDonnee * facteur);
        this.argentDonne = (int)(this.argentDonne * facteur);
    }

    public Monstre copier() {
        try {
            return this.getClass().getDeclaredConstructor().newInstance();
        } catch (Exception e) {
            throw new RuntimeException("Impossible de copier le monstre " + nom, e);
        }
    }
}
