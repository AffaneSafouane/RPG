package view;

import character.player.Joueur;
import character.monster.Monstre;
import inventory.potion.CataloguePotion;
import inventory.weapon.CatalogueArme;
import map.Carte;

import java.util.ArrayList;

public interface IVue {
    void afficherMessage(String message);
    void afficherCarte(Carte carte);
    void afficherStatistiques(Joueur joueur);
    void afficherInventaire(Joueur joueur);
    void afficherMagasin(ArrayList<CatalogueArme> armes, ArrayList<CataloguePotion> potions, Joueur joueur);
    void afficherCombat(Joueur joueur, Monstre monstre);
    String lireEntree();
    int lireChoix();
    void effacerVue();
}
