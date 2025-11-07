package map;

public enum TypeCase {
    VIDE('.'),
    MONSTRE('M'),
    OBSTACLE('O'),
    MAGASIN('$');

    private final char symbole;

    TypeCase(char symbole) {
        this.symbole = symbole;
    }

    public char getSymbole() { return symbole; }

    public boolean estTraversable() {
        return this == VIDE || this == MONSTRE || this == MAGASIN;
    }
}
