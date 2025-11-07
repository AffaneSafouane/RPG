package view;

import character.player.Joueur;
import character.monster.Monstre;
import inventory.*;
import inventory.potion.CataloguePotion;
import inventory.potion.Potion;
import inventory.weapon.Arme;
import inventory.weapon.CatalogueArme;
import map.Carte;
import map.Case;

import java.util.ArrayList;
import java.util.Scanner;

public class VueConsole implements IVue {
    private final Scanner scanner;

    public VueConsole() {
        scanner = new Scanner(System.in);
    }

    @Override
    public void afficherMessage(String message) {
        System.out.println(message);
    }

    @Override
    public void afficherCarte(Carte carte) {
        System.out.println("\n=== CARTE DU DONJON ===");
        Case[][] grille = carte.getGrille();

        for (int y = 0; y < carte.getHauteur(); y++) {
            for (int x = 0; x < carte.getLargeur(); x++) {
                if (y == carte.getJoueurY() && x == carte.getJoueurX()) {
                    System.out.print("[J] ");
                } else if (grille[y][x].getMonstre() != null) {
                    Monstre m = grille[y][x].getMonstre();
                    System.out.print("[" + (m.getSymboleAffichage()) + "] ");
                } else {
                    System.out.print("[" + grille[y][x].getType().getSymbole() + "] ");
                }
            }
            System.out.println();
        }

        System.out.println("Légende: J=Vous, M=Monstre, O=Obstacle, $=Magasin, B=Boss/Sortie");
    }

    @Override
    public void afficherStatistiques(Joueur joueur) {
        System.out.println("\n=== STATISTIQUES ===");
        System.out.println("Nom: " + joueur.getNom() + " | Caste: " + joueur.getCaste().getNom());
        System.out.println("Niveau: " + joueur.getNiveau() + " | XP: " + joueur.getXp() + "/" + joueur.getXpProchainNiveau());
        System.out.println("PV: " + joueur.getPointsDeVie() + "/" + joueur.getPointsDeVieMax());
        System.out.println("Mana: " + joueur.getMana() + "/" + joueur.getManaMax());
        System.out.println("Attaque: " + joueur.getAttaque() + " | Défense: " + joueur.getDefense());
        System.out.println("Argent: " + joueur.getArgent() + " pièces d'or");

        Arme armeEquipee = joueur.getInventaire().getArmeEquipee();
        if (armeEquipee != null) {
            System.out.println("Arme équipée: " + armeEquipee.getNom() + " (+" + armeEquipee.getPower() + " ATQ)");
        } else {
            System.out.println("Arme équipée: Aucune");
        }
    }

    @Override
    public void afficherInventaire(Joueur joueur) {
        System.out.println("=== INVENTAIRE ===");
        System.out.println("Argent: " + joueur.getArgent() + " pièces");

        Inventaire inv = joueur.getInventaire();

        System.out.println("\nArmes:");
        if (inv.getArmes().isEmpty()) {
            System.out.println("\nAucune arme");
        } else {
            for (int i = 0; i < inv.getArmes().size(); i++) {
                Arme arme = inv.getArmes().get(i);
                String equipee = arme == inv.getArmeEquipee() ? " [ÉQUIPÉE]" : "";
                System.out.println("  " + (i+1) + ". " + arme.getNom() +
                        " (Dégâts: " + arme.getPower() + ")" + equipee);
            }
        }

        System.out.println("\nPotions:");
        if (inv.getPotions().isEmpty()) {
            System.out.println("\nAucune potion");
        } else {
            for (int i = 0; i < inv.getPotions().size(); i++) {
                Potion potion = inv.getPotions().get(i);
                System.out.println("  " + (i+1) + ". " + potion.getNom() +
                        " (Soin: " + potion.getSoin() + " PV)");
            }
        }
    }

    @Override
    public void afficherMagasin(ArrayList<CatalogueArme> armes, ArrayList<CataloguePotion> potions, Joueur joueur) {
        System.out.println("\n--- ARMES ---");
        for (int i = 0; i < armes.size(); i++) {
            CatalogueArme arme = armes.get(i);
            System.out.println("  " + (i+1) + ". " + arme.getNom() +
                    " - Dégâts: " + arme.getPuissance() +
                    " - Prix: " + arme.getPrix() + " or");
        }

        System.out.println("\n--- POTIONS ---");
        for (int i = 0; i < potions.size(); i++) {
            CataloguePotion catalogue = potions.get(i);
            System.out.printf("%d. %s\n", armes.size() + i + 1, catalogue);
        }

        System.out.printf("\nVotre argent: %d gold\n", joueur.getArgent());
    }

    @Override
    public void afficherCombat(Joueur joueur, Monstre monstre) {
        System.out.println("\nX COMBAT X");
        System.out.println("Vous: " + joueur.getPointsDeVie() + "/" +
                joueur.getPointsDeVieMax() + " PV");
        System.out.println(monstre.getNom() + ": " + monstre.getPointsDeVie() +
                "/" + monstre.getPointsDeVieMax() + " PV");
    }

    @Override
    public String lireEntree() {
        return scanner.nextLine().trim();
    }

    @Override
    public int lireChoix() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    @Override
    public void effacerVue() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}
