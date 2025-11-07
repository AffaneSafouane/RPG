package character.player;

public class Guerrier extends Joueur {
    public Guerrier(String nom) {
        super(nom, 120, 15, 12, 60, Caste.GUERRIER);
    }

    @Override
    public int calculerDegats() {
        int degats = super.calculerDegats();
        return degats + (int)(Math.random() * 4);
    }
}
