package character.player;

public class Voleur extends Joueur {
    public Voleur(String nom) {
        super(nom, 90, 10, 6, 90, Caste.VOLEUR);
    }

    @Override
    public int calculerDegats() {
        int degats = super.calculerDegats();
        // Coup critique
        if (Math.random() < 0.2) degats *= 2;
        return degats;
    }
}
