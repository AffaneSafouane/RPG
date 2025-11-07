package character.monster.boss;

import character.monster.Monstre;
import character.player.Joueur;
import game.Jeu;

public class Boss extends Monstre {
    public Boss(String nom, int pv, int attaque, int defense, int xp, int argent, String description) {
        super(nom, pv, attaque, defense, xp, argent, description);
    }

    @Override
    public char getSymboleAffichage() {
        return 'B';
    }

    @Override
    public int calculerDegats() {
        return attaque + (int)(Math.random() * 12);
    }

    public void apresCombat(Jeu jeu) {
        Joueur j = jeu.getJoueur();
        j.soigner(j.getPointsDeVieMax());

        jeu.victoire();
    }
}
