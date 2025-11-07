package character.monster.faible;

import character.monster.Monstre;
import character.player.Joueur;

public abstract class MonstreFaible extends Monstre {
    public MonstreFaible(String nom, int pv, int attaque, int defense, int xp, int argent, String description) {
        super(nom, pv, attaque, defense, xp, argent, description);
    }

    @Override
    public int calculerDegats() {
        return attaque + (int)(Math.random() * 3);
    }
}

