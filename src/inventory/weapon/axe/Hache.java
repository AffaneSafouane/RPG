package inventory.weapon.axe;

import inventory.weapon.Arme;

public abstract class Hache extends Arme {
    public Hache(String name, int power, int price) {
        super(name, power, price);
    }

    @Override
    public int calculerDegats() {
        if (Math.random() < 0.15) return power + 10;
        return power;
    }
}
