package inventory.weapon;

import inventory.weapon.axe.HacheDeGuerre;
import inventory.weapon.bow.ArcElfique;
import inventory.weapon.bow.ArcSimple;
import inventory.weapon.sword.EpeeCourte;
import inventory.weapon.sword.EpeeLegendaire;
import inventory.weapon.sword.EpeeLongue;

import java.util.Random;

public class ArmeFactory {
    private static final Random RANDOM = new Random();

    public static Arme creer(TypeArme type) {
        return switch (type) {
            case DAGUE -> new Dague();
            case EPEE_COURTE -> new EpeeCourte();
            case ARC -> new ArcSimple();
            case EPEE_LONGUE -> new EpeeLongue();
            case HACHE -> new HacheDeGuerre();
            case ARC_ELFIQUE -> new ArcElfique();
            case EPEE_LEGENDAIRE -> new EpeeLegendaire();
        };
    }
}
