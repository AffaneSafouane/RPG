import game.Jeu;
import view.VueConsole;
import view.IVue;

public class Main {
    public static void main(String[] args) {
        IVue consoleVue = new VueConsole();
        Jeu monJeu = new Jeu(consoleVue);
        monJeu.demarrer();
    }
}