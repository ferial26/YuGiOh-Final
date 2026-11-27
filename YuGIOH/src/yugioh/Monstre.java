package yugioh;

// Auteur AISSANI Mehdi 232331573312 — Membre 1 (Partie 1 : Carte et Monstre)

// "extends Carte" veut dire qu'un Monstre est une Carte avec des stats de combat en plus
public class Monstre extends Carte {
    // J'ajoute atk et def en int et en private pour garder les memes regles d'encapsulation que Carte
    private int atk;
    private int def;

    // Constructeur qui recupere les infos de Carte plus l'ATK et la DEF du monstre
    public Monstre(String nom, String description, int atk, int def) {
        // "super(...)" appelle le constructeur de Carte en premier pour initialiser nom et description
        super(nom, description);
        // Une fois la partie Carte initialisee, j'affecte les statistiques propres au monstre
        this.atk = atk;
        this.def = def;
    }

    // Getter pour lire l'ATK pendant les comparaisons de combat
    public int getAtk() {
        return atk;
    }

    // Setter pour modifier l'ATK si un effet ou un test change cette valeur
    public void setAtk(int atk) {
        this.atk = atk;
    }

    // Getter pour lire la DEF du monstre
    public int getDef() {
        return def;
    }

    // Setter pour modifier la DEF si besoin
    public void setDef(int def) {
        this.def = def;
    }

    // "@Override" indique que je remplace le toString() par defaut de Java pour un affichage lisible
    @Override
    public String toString() {
        // J'utilise getNom() et getDescription() car nom et description sont private dans Carte
        return getNom() + " (" + getDescription() + ") | ATK: " + atk + " | DEF: " + def;
    }
}

