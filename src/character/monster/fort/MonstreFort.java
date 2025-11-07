package character.monster.fort;

import character.monster.Monstre;

public class MonstreFort extends Monstre {
    public MonstreFort(String nom, int pv, int attaque, int defense, int xp, int argent, String description) {
        super(nom, pv, attaque, defense, xp, argent, description);
    }

    @Override
    public int calculerDegats() {
        return attaque + (int)(Math.random() * 10);
    }
}
