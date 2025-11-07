package inventory.weapon.sword;

import inventory.weapon.Arme;

public abstract class Epee extends Arme {
    public Epee(String name, int power, int price) {
        super(name, power, price);
    }

    @Override
    public int calculerDegats() {
        // Les épées font +2 dégâts bonus
        return power + 2;
    }
}
