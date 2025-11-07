package inventory.potion;

import java.util.Random;

public class PotionFactory {
    private static final Random RANDOM = new Random();

    public static Potion creer(TypePotion type) {
        return switch (type) {
            case PETITE -> new PetitePotion();
            case MOYENNE -> new PotionMoyenne();
            case GRANDE -> new GrandePotion();
            case MEGA -> new MegaPotion();
        };
    }
}
