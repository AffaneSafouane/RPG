package character.player;

public class JoueurFactory {
    public static Joueur creer(String nom, Caste caste) {
        return switch (caste) {
            case SORCIER -> new Sorcier(nom);
            case ELFE -> new Elfe(nom);
            case GUERRIER -> new Guerrier(nom);
            case VOLEUR -> new Voleur(nom);
        };
    }
}
