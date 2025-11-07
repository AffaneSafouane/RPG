package character.monster.moyen;

import character.monster.Monstre;

public abstract class MonstreMoyen extends Monstre {
    public MonstreMoyen(String nom, int pv, int attaque, int defense, int xp, int argent, String description) {
        super(nom, pv, attaque, defense, xp, argent, description);
    }

    @Override
    public int calculerDegats() {
        return attaque + (int)(Math.random() * 6);
    }
}

