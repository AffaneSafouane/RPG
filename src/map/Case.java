package map;

import character.monster.Monstre;

public class Case {
    private TypeCase type;
    private Monstre monstre;

    public Case(TypeCase type) {
        this.type = type;
    }

    public TypeCase getType() { return type; }
    public void setType(TypeCase type) {
        this.type = type;
        if (type != TypeCase.MONSTRE) {
            this.monstre = null;
        }
    }
    public Monstre getMonstre() { return monstre; }
    public void setMonstre(Monstre monstre) {
        this.monstre = monstre;
        this.type = TypeCase.MONSTRE;
    }

    public boolean estVide() {
        return type == TypeCase.VIDE;
    }

    public boolean estTraversable() {
        return type.estTraversable();
    }

    public boolean contientMonstre() {
        return type == TypeCase.MONSTRE && monstre != null;
    }

    public void nettoyer() {
        this.type = TypeCase.VIDE;
        this.monstre = null;
    }
}
