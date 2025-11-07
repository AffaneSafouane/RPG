package character;

public abstract class Personnage {
    protected String nom;
    protected int pointsDeVie;
    protected int pointsDeVieMax;
    protected int attaque;
    protected int defense;

    public Personnage(String nom, int pvMax, int attaque, int defense) {
        this.nom = nom;
        this.pointsDeVieMax = pvMax;
        this.pointsDeVie = pvMax;
        this.attaque = attaque;
        this.defense = defense;
    }

    public void attaquer(Personnage cible) {
        System.out.println(this.nom + " attaque " + cible.nom + " !");
        cible.subirDegats(this.attaque);
    }

    public void subirDegats(int degats) {
        this.pointsDeVie -= degats;
        if (this.pointsDeVie < 0) {
            this.pointsDeVie = 0;
        }
        if (!this.estEnVie()) {
            System.out.println(this.nom + " est vaincu.");
        }
    }

    public void soigner(int montant) {
        pointsDeVie = Math.min(pointsDeVieMax, pointsDeVie + montant);
    }

    public boolean estEnVie() {
        return this.pointsDeVie > 0;
    }

    public String getNom() { return nom; }
    public int getPointsDeVie() { return pointsDeVie; }
    public int getAttaque() { return attaque; }
    public int getDefense() { return defense; }
    public int getPointsDeVieMax() { return pointsDeVieMax; }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setPointsDeVie(int pointsDeVie) {
        this.pointsDeVie = pointsDeVie;
    }

    public void setPointsDeVieMax(int pointsDeVieMax) {
        this.pointsDeVieMax = pointsDeVieMax;
    }

    public void setAttaque(int attaque) {
        this.attaque = attaque;
    }

    public void setDefense(int defense) {
        this.defense = defense;
    }

    public abstract int calculerDegats();
}
