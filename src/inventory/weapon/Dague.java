package inventory.weapon;

public class Dague extends Arme {
    public Dague() {
        super("Dague", 5, 25);
    }

    @Override
    public int calculerDegats() {
        // 20% de chance de critique (double dégâts)
        if (Math.random() < 0.2) {
            return power * 2;
        }
        return power;
    }
}
