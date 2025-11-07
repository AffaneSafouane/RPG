package character.monster;

import character.monster.faible.*;
import character.monster.moyen.*;
import character.monster.fort.*;
import character.monster.boss.*;

import java.util.List;
import java.util.Random;

public class MonstreFactory {
    private static final Random RANDOM = new Random();

    public static Monstre creer(TypeMonstre type) {
        return switch (type) {
            // Faibles
            case SLIME -> new Slime();
            case GOBELIN -> new Gobelin();
            case CHAUVE_SOURIS -> new ChauveSouris();

            // Moyens
            case ORC -> new Orc();
            case SQUELETTE -> new Squelette();
            case ARAIGNEE -> new Araignee();
            case LOUP -> new Loup();

            // Forts
            case TROLL -> new Troll();
            case GOLEM -> new Golem();
            case ZOMBIE -> new Zombie();

            // Boss
            case DRAGON -> new Dragon();

            default -> throw new IllegalArgumentException("Type de monstre inconnu : " + type);
        };
    }

    // ---- Création d’un monstre aléatoire par catégorie ----
    public static Monstre creerAleatoire(DifficulteMonstre categorie) {
        List<Monstre> pool = switch (categorie) {
            case FAIBLE -> List.of(new Slime(), new Gobelin(), new ChauveSouris());
            case MOYEN -> List.of(new Orc(), new Squelette(), new Araignee());
            case FORT -> List.of(new Troll(), new Golem(), new Zombie());
            case BOSS -> List.of(new Dragon());
        };

        Monstre base = pool.get(RANDOM.nextInt(pool.size()));

        // On retourne une copie pour éviter de réutiliser le même objet
        return creerVariant(base);
    }

    // ---- Création d’un monstre avec variation de stats ----
    public static Monstre creerVariant(Monstre base) {
        double variation = 0.8 + RANDOM.nextDouble() * 0.4; // Entre 0.8 et 1.2

        Monstre copie = base.copier();
        copie.appliquerVariation(variation);

        if (variation > 1.1) {
            copie.setNom(base.getNom() + " (Fort)");
        } else if (variation < 0.9) {
            copie.setNom(base.getNom() + " (Faible)");
        }

        return copie;
    }

    // ---- Création d’un monstre aléatoire global ----
    public static Monstre creerAleatoireGlobal() {
        int r = RANDOM.nextInt(100);
        if (r < 50) return creerAleatoire(DifficulteMonstre.FAIBLE);
        if (r < 80) return creerAleatoire(DifficulteMonstre.MOYEN);
        if (r < 95) return creerAleatoire(DifficulteMonstre.FORT);
        return creerAleatoire(DifficulteMonstre.BOSS);
    }
}
