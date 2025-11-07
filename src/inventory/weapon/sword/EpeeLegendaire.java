package inventory.weapon.sword;

public class EpeeLegendaire extends Epee {
    public EpeeLegendaire() {
        super("Excalibur", 25, 500);
    }

    @Override
    public int calculerDegats() {
        if (Math.random() < 0.25) return power * 4;
        return super.calculerDegats();
    }
}