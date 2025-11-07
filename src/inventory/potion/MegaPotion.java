package inventory.potion;

import character.player.Joueur;

public class MegaPotion extends Potion {
    public MegaPotion() {
        super("Méga potion", 150, 100);
    }

    // Exemple d'effet spécial pour la méga potion
    @Override
    public void appliquerEffet(Joueur joueur) {
        super.appliquerEffet(joueur);
        joueur.recupererMana(20); // ou buff temporaire
    }
}
