package inventory;

import character.player.Joueur;
import inventory.potion.Potion;
import inventory.weapon.Arme;

import java.util.ArrayList;

public class Inventaire {
    private final ArrayList<Arme> armes;
    private final ArrayList<Potion> potions;
    private Arme armeEquipee;

    public Inventaire() {
        this.armes = new ArrayList<>();
        this.potions = new ArrayList<>();
    }

    public void ajouterArme(Arme arme) {
        armes.add(arme);
        if (armeEquipee == null) {
            armeEquipee = arme;
        }
    }

    public void ajouterPotion(Potion potion) {
        potions.add(potion);
    }

    public void equiperArme(int index) {
        if (index >= 0 && index < armes.size()) {
            armeEquipee = armes.get(index);
        }
    }

    public void retirerArme(Arme arme) {
        armes.remove(arme);
        if (armeEquipee == arme) {
            armeEquipee = armes.isEmpty() ? null : armes.getFirst();
        }
    }

    public boolean utiliserPotion(int index, Joueur joueur) {
        if (index >= 0 && index < potions.size()) {
            Potion potion = potions.remove(index);
            joueur.soigner(potion.getSoin());
            return true;
        }
        return false;
    }

    public Arme getArmeEquipee() { return armeEquipee; }
    public ArrayList<Arme> getArmes() { return armes; }
    public ArrayList<Potion> getPotions() { return potions; }
}
