package character.player;

public class Elfe extends Joueur {
    public Elfe(String nom) {
        super(nom, 100, 14, 8, 80, Caste.ELFE);
    }

    @Override
    public int calculerDegats() {
        int degats = super.calculerDegats();
        return degats + (int)(Math.random() * 6);
    }
}
