package game;

import character.player.Caste;
import character.monster.Monstre;
import character.player.JoueurFactory;
import inventory.*;
import inventory.potion.CataloguePotion;
import inventory.potion.Potion;
import inventory.potion.TypePotion;
import inventory.weapon.Arme;
import inventory.weapon.CatalogueArme;
import inventory.weapon.TypeArme;
import map.*;
import character.player.Joueur;
import view.IVue;

import java.util.ArrayList;

public class Jeu {
    private Joueur joueur;
    private Carte carte;
    private final IVue vue;
    private ArrayList<CatalogueArme> catalogueArmes;
    private ArrayList<CataloguePotion> cataloguePotions;
    private boolean enCours;

    public Jeu(IVue vue) {
        this.vue = vue;
        this.enCours = true;
        initialiserMagasin();
    }

    private void initialiserMagasin() {
        catalogueArmes = new ArrayList<>();
        for (TypeArme type : TypeArme.values()) {
            catalogueArmes.add(new CatalogueArme(type));
        }

        cataloguePotions = new ArrayList<>();
        for (TypePotion type : TypePotion.values()) {
            cataloguePotions.add(new CataloguePotion(type));
        }
    }

    public void demarrer() {
        System.out.println("Bienvenue dans le Donjon Noir !");

        creerPersonnage();
        carte = new Carte();

        vue.afficherMessage("\nVotre quête - Atteindre la sortie !");

        while (enCours && joueur.estEnVie()) {
            menuPrincipal();
        }

        if (!joueur.estEnVie()) {
            vue.afficherMessage("\nGAME OVER - Vous êtes mort...");
        }
    }

    private void creerPersonnage() {
        vue.afficherMessage("\n=== CRÉATION DU PERSONNAGE ===");
        vue.afficherMessage("Entrez votre nom:");
        String nom = vue.lireEntree();

        vue.afficherMessage("\nChoisissez votre caste:");
        Caste[] castes = Caste.values();
        for (int i = 0; i < castes.length; i++) {
            Caste c = castes[i];
            Joueur temp = JoueurFactory.creer("Prototype", c);
            vue.afficherMessage((i + 1) + ". " + c.getNom() +
                    " (PV: " + temp.getPointsDeVie() +
                    ", ATQ: " + temp.getAttaque() +
                    ", DEF: " + temp.getDefense() +
                    ", Mana: " + temp.getMana() + ")");
        }

        int choix = vue.lireChoix();
        while (choix < 1 || choix > castes.length) {
            vue.afficherMessage("Choix invalide. Réessayez:");
            choix = vue.lireChoix();
        }

        joueur = JoueurFactory.creer(nom, castes[choix - 1]);
        vue.afficherMessage("\nPersonnage créé avec succès !");
    }

    private void menuPrincipal() {
        vue.effacerVue();
        vue.afficherStatistiques(joueur);
        vue.afficherCarte(carte);

        vue.afficherMessage("\n=== MENU PRINCIPAL ===");
        vue.afficherMessage("1. Consulter l'inventaire");
        vue.afficherMessage("2. Utiliser une potion");
        vue.afficherMessage("3. Équiper une arme");
        vue.afficherMessage("4. Quitter");
        vue.afficherMessage("\n(z=haut, s=bas, q=gauche, d=droite)");

        String choix = vue.lireEntree();

        switch (choix) {
            case "z", "s", "q", "d" -> menuDeplacement(choix);
            case "1" -> vue.afficherInventaire(joueur);
            case "2" -> utiliserPotion();
            case "3" -> equiperArme();
            case "4" -> {
                enCours = false;
                vue.afficherMessage("Merci d'avoir joué !");
                afficherStatistiquesFinales();
            }
            default -> vue.afficherMessage("Choix invalide.");
        }
    }

    private void menuDeplacement(String direction) {
        int dx = 0, dy = 0;
        switch (direction) {
            case "z" -> dy = -1;
            case "s" -> dy = 1;
            case "q" -> dx = -1;
            case "d" -> dx = 1;
            default -> {
                vue.afficherMessage("Direction invalide.");
                return;
            }
        }

        if (carte.deplacer(dx, dy)) {
            Case caseActuelle = carte.getCaseActuelle();

            switch (caseActuelle.getType()) {
                case MONSTRE -> {
                    if (caseActuelle.getMonstre() != null) {
                        rencontrerMonstre(caseActuelle.getMonstre());
                    }
                }
                case MAGASIN -> {
                    ouvrirMagasin();
                }
                case VIDE -> vue.afficherMessage("Vous avancez prudemment...");
            }
        } else {
            vue.afficherMessage("Impossible de se déplacer dans cette direction !");
        }
    }

    private void rencontrerMonstre(Monstre monstre) {
        vue.afficherMessage("\n⚔ Attention ! Un " + monstre.getNom() + " apparaît !");

        vue.afficherMessage("\n1. Combattre");
        vue.afficherMessage("2. Fuir");

        int choix = vue.lireChoix();

        if (choix == 1) {
            combat(monstre);
        } else {
            tenterFuite(monstre);
        }
    }

    private void tenterFuite(Monstre monstre) {
        vue.afficherMessage("Vous tentez de fuir...");

        if (Math.random() < 0.5) {
            vue.afficherMessage("✓ Vous avez réussi à fuir !");
            carte.fuirVersCaseLibre();
        } else {
            vue.afficherMessage("✗ La fuite a échoué ! Le monstre vous attaque !");
            combat(monstre);
        }
    }

    private void combat(Monstre monstre) {
        vue.afficherMessage("\n=== COMBAT ===");

        while (joueur.estEnVie() && monstre.estEnVie()) {
            vue.afficherCombat(joueur, monstre);

            vue.afficherMessage("\n1. Attaquer");
            vue.afficherMessage("2. Utiliser une potion");
            vue.afficherMessage("3. Tenter de fuir");

            int choix = vue.lireChoix();

            switch (choix) {
                case 1 -> attaquerMonstre(monstre);
                case 2 -> {
                    utiliserPotion();
                    if (monstre.estEnVie()) {
                        monstreAttaque(monstre);
                    }
                }
                case 3 -> {
                    if (tenterFuiteCombat()) {
                        return;
                    }
                    monstreAttaque(monstre);
                }
                default -> {
                    vue.afficherMessage("Action invalide ! Le monstre profite de votre hésitation !");
                    monstreAttaque(monstre);
                }
            }
        }

        if (!monstre.estEnVie()) {
            victoireCombat(monstre);
        }
    }

    private void attaquerMonstre(Monstre monstre) {
        int degats = Math.max(1, joueur.calculerDegats() - monstre.getDefense());
        monstre.subirDegats(degats);
        vue.afficherMessage("⚔ Vous infligez " + degats + " dégâts au " + monstre.getNom() + " !");

        if (monstre.estEnVie()) {
            monstreAttaque(monstre);
        }
    }

    private void monstreAttaque(Monstre monstre) {
        int degatsSubis = Math.max(1, monstre.calculerDegats() - joueur.getDefense());
        joueur.subirDegats(degatsSubis);
        vue.afficherMessage("💥 Le " + monstre.getNom() + " vous inflige " + degatsSubis + " dégâts !");
    }

    private boolean tenterFuiteCombat() {
        vue.afficherMessage("Vous tentez de fuir...");

        if (Math.random() < 0.3) {
            vue.afficherMessage("✓ Vous avez réussi à fuir le combat !");
            carte.fuirVersCaseLibre();
            return true;
        } else {
            vue.afficherMessage("✗ La fuite a échoué !");
            return false;
        }
    }

    private void victoireCombat(Monstre monstre) {
        vue.afficherMessage("\n🎉 Victoire ! Le " + monstre.getNom() + " est vaincu !");

        int xpGagne = monstre.getExperienceDonnee();
        int orGagne = monstre.getArgentDonne();

        joueur.gagnerRecompense(xpGagne, orGagne);

        vue.afficherMessage("Vous gagnez " + xpGagne + " XP et " + orGagne + " pièces d'or !");

        carte.nettoyerCaseActuelle();

        monstre.apresCombat(this);
    }

    private void ouvrirMagasin() {
        vue.afficherMessage("\n=== $ Bienvenue au magasin ! $ ===");

        boolean continuer = true;
        while (continuer) {
            vue.afficherMagasin(catalogueArmes, cataloguePotions, joueur);
            vue.afficherMessage("\nChoisissez un article (0 pour quitter) :");

            int choix = vue.lireChoix();

            if (choix == 0) {
                continuer = false;
                vue.afficherMessage("À bientôt !");
            } else if (choix >= 1 && choix <= catalogueArmes.size()) {
                acheterArme(choix - 1);
            } else if (choix > catalogueArmes.size() &&
                    choix <= catalogueArmes.size() + cataloguePotions.size()) {
                acheterPotion(choix - catalogueArmes.size() - 1);
            } else {
                vue.afficherMessage("Choix invalide.");
            }
        }
    }

    private void acheterArme(int index) {
        CatalogueArme catalogue = catalogueArmes.get(index);

        if (joueur.depenser(catalogue.getPrix())) {
            Arme nouvelleArme = catalogue.creerArme();
            joueur.getInventaire().ajouterArme(nouvelleArme);
            vue.afficherMessage(nouvelleArme.getNom() + " acheté !");
        } else {
            vue.afficherMessage("Pas assez d'argent ! (Coût: " + catalogue.getPrix() + " or)");
        }
    }

    private void acheterPotion(int index) {
        CataloguePotion catalogue = cataloguePotions.get(index);

        if (joueur.depenser(catalogue.getPrix())) {
            Potion nouvellePotion = catalogue.creerPotion();
            joueur.getInventaire().ajouterPotion(nouvellePotion);
            vue.afficherMessage(nouvellePotion.getNom() + " acheté !");
        } else {
            vue.afficherMessage("Pas assez d'argent ! (Coût: " + catalogue.getPrix() + " or)");
        }
    }

    private void utiliserPotion() {
        Inventaire inv = joueur.getInventaire();

        if (inv.getPotions().isEmpty()) {
            vue.afficherMessage("Vous n'avez aucune potion !");
            return;
        }

        vue.afficherMessage("\nPotions disponibles:");
        for (int i = 0; i < inv.getPotions().size(); i++) {
            Potion p = inv.getPotions().get(i);
            vue.afficherMessage((i+1) + ". " + p.getNom() + " (Soin: " + p.getSoin() + " PV)");
        }
        vue.afficherMessage("0. Annuler");

        int choix = vue.lireChoix();

        if (choix > 0 && choix <= inv.getPotions().size()) {
            if (inv.utiliserPotion(choix - 1, joueur)) {
                vue.afficherMessage("Potion utilisée ! PV restaurés.");
            }
        }
    }

    private void equiperArme() {
        Inventaire inv = joueur.getInventaire();

        if (inv.getArmes().isEmpty()) {
            vue.afficherMessage("Vous n'avez aucune arme !");
            return;
        }

        vue.afficherMessage("\nArmes disponibles:");
        for (int i = 0; i < inv.getArmes().size(); i++) {
            Arme arme = inv.getArmes().get(i);
            String equipee = arme == inv.getArmeEquipee() ? " [ÉQUIPÉE]" : "";
            vue.afficherMessage((i + 1) + ". " + arme.getNom() +
                    " (Puissance: " + arme.getPower() + ")" + equipee);
        }
        vue.afficherMessage("0. Annuler");

        int choix = vue.lireChoix();

        if (choix > 0 && choix <= inv.getArmes().size()) {
            Arme armeChoisie = inv.getArmes().get(choix - 1);
            inv.equiperArme(choix - 1);
            vue.afficherMessage("Vous équipez: " + armeChoisie.getNom());
        }
    }

    private void afficherStatistiquesFinales() {
        vue.afficherMessage("\n=== Statistiques finales ===");
        vue.afficherStatistiques(joueur);
    }

    public void victoire() {
        vue.afficherMessage("\n╔════════════════════════════╗");
        vue.afficherMessage("║    🎊 VICTOIRE ! 🎊        ║");
        vue.afficherMessage("╚════════════════════════════╝");
        vue.afficherMessage("\nFélicitations " + joueur.getNom() + " !");
        vue.afficherMessage("Vous avez vaincu le boss final et terminé le donjon !");
        afficherStatistiquesFinales();
        enCours = false;
    }

    public Joueur getJoueur() {
        return joueur;
    }
}
