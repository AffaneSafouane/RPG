package inventory.weapon.bow;

public class ArcElfique extends Arc {
    public ArcElfique() {
        super("Arc elfique", 18, 200);
    }

    @Override
    public int calculerDegats() {
        if (Math.random() < 0.1) {
            return power + 5;
        }
        return super.calculerDegats();
    }
}
