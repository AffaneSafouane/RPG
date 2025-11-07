package character.player;

public class Sorcier extends Joueur {
    public Sorcier(String nom) {
        super(nom, 80, 12, 5, 100, Caste.SORCIER);
    }

    @Override
    public int calculerDegats() {
        int degats = super.calculerDegats();
        return degats + (int)(Math.random() * 8);
    }
}
