package map;

import character.monster.DifficulteMonstre;
import character.monster.Monstre;
import character.monster.MonstreFactory;
import character.monster.TypeMonstre;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Carte {
    private static final int LARGEUR = 5;
    private static final int HAUTEUR = 5;

    private final Case[][] grille;
    private int joueurX;
    private int joueurY;
    private final Random random;

    public Carte() {
        this.grille = new Case[HAUTEUR][LARGEUR];
        this.joueurX = 0;
        this.joueurY = 0;
        this.random = new Random();
        initialiser();
    }

    private void initialiser() {
        initialiserGrille();
        placerJoueur();
        placerBoss();
        placerMagasins();
        placerMonstresAleatoires();
        placerObstacles();
    }

    private void initialiserGrille() {
        for (int i = 0; i < HAUTEUR; i++) {
            for (int j = 0; j < LARGEUR; j++) {
                grille[i][j] = new Case(TypeCase.VIDE);
            }
        }
    }

    private void placerJoueur() {
        joueurX = 0;
        joueurY = 0;
    }

    private void placerBoss() {
        Monstre boss = MonstreFactory.creer(TypeMonstre.DRAGON);
        grille[HAUTEUR-1][LARGEUR-1].setMonstre(boss);
    }

    private void placerMagasins() {
        if (LARGEUR > 3) {
            grille[0][LARGEUR/2].setType(TypeCase.MAGASIN);
        }
        if (HAUTEUR > 3) {
            grille[HAUTEUR/2][0].setType(TypeCase.MAGASIN);
        }
    }

    private void placerMonstresAleatoires() {
        int nbMonstres = (LARGEUR * HAUTEUR) / 5;
        for (int i = 0; i < nbMonstres; i++) {
            Position pos = trouverPositionVide();
            if (pos != null) {
                double progression = calculerProgression(pos.x, pos.y);
                DifficulteMonstre difficulte = choisirDifficulteSelonProgression(progression);
                Monstre monstre = MonstreFactory.creerAleatoire(difficulte);
                grille[pos.y][pos.x].setMonstre(monstre);
            }
        }
    }

    private void placerObstacles() {
        int nbObstacles = (LARGEUR * HAUTEUR) / 8;
        for (int i = 0; i < nbObstacles; i++) {
            Position pos = trouverPositionVide();
            if (pos != null) {
                grille[pos.y][pos.x].setType(TypeCase.OBSTACLE);
            }
        }
    }

    private Position trouverPositionVide() {
        int tentatives = 0;
        int maxTentatives = LARGEUR * HAUTEUR;

        while (tentatives < maxTentatives) {
            int x = random.nextInt(LARGEUR);
            int y = random.nextInt(HAUTEUR);

            if (x == joueurX && y == joueurY) {
                tentatives++;
                continue;
            }

            if (grille[y][x].estVide()) {
                return new Position(x, y);
            }
            tentatives++;
        }
        return null;
    }

    private double calculerProgression(int x, int y) {
        return ((double)(x + y)) / (LARGEUR + HAUTEUR - 2);
    }

    private DifficulteMonstre choisirDifficulteSelonProgression(double progression) {
        if (progression < 0.3) return DifficulteMonstre.FAIBLE;
        if (progression < 0.6) return DifficulteMonstre.MOYEN;
        return DifficulteMonstre.FORT;
    }

    public boolean deplacer(int dx, int dy) {
        int nouveauX = joueurX + dx;
        int nouveauY = joueurY + dy;

        if (nouveauX >= 0 && nouveauX < LARGEUR && nouveauY >= 0 && nouveauY < HAUTEUR) {

            TypeCase typeCase = grille[nouveauY][nouveauX].getType();

            if (!typeCase.estTraversable()) {
                return false;
            }

            joueurX = nouveauX;
            joueurY = nouveauY;

            return true;
        }
        return false;
    }

    public boolean estDansLimites(int x, int y) {
        return x >= 0 && x < LARGEUR && y >= 0 && y < HAUTEUR;
    }

    public Case getCaseActuelle() {
        return grille[joueurY][joueurX];
    }

    public void nettoyerCaseActuelle() {
        Case caseActuelle = getCaseActuelle();
        caseActuelle.nettoyer();
    }

    public boolean fuirVersCaseLibre() {
        int[][] directions = {
                {1, 0},   // droite
                {-1, 0},  // gauche
                {0, 1},   // bas
                {0, -1}   // haut
        };

        List<int[]> libres = new ArrayList<>();

        for (int[] d : directions) {
            int nx = joueurX + d[0];
            int ny = joueurY + d[1];

            if (estDansLimites(nx, ny)) {
                Case c = grille[ny][nx];

                if (c.estVide() && c.getType() == TypeCase.VIDE) {
                    libres.add(d);
                }
            }
        }

        if (libres.isEmpty()) {
            return false;
        }

        int[] choix = libres.get(new Random().nextInt(libres.size()));
        return deplacer(choix[0], choix[1]);
    }


    public int getLargeur() { return LARGEUR; }
    public int getHauteur() { return HAUTEUR; }
    public Case[][] getGrille() { return grille; }
    public int getJoueurX() { return joueurX; }
    public int getJoueurY() { return joueurY; }

    private static class Position {
        final int x;
        final int y;

        Position(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public int getX() { return x; }
        public int getY() { return y; }
    }
}
