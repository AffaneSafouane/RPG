package inventory.weapon.bow;

import inventory.weapon.Arme;

public abstract class Arc extends Arme {
    public Arc(String name, int power, int price) {
        super(name, power, price);
    }

    @Override
    public int calculerDegats() {
        if (Math.random() < 0.1) {
            return power + 2;
        }
        return power;
    }
}
