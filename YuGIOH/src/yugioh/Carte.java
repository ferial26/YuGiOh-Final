package yugioh;

// Auteur AISSANI Mehdi 232331573312 — Membre 1 (Partie 1 : Carte et Monstre)

// Je cree la classe Carte comme base commune pour toutes les cartes du jeu
public class Carte {
    // Je mets nom et description en private pour forcer l'acces via les getters/setters (encapsulation)
    private String nom;
    private String description;

    // Constructeur appele avec "new Carte(...)" pour initialiser obligatoirement ces deux champs
    public Carte(String nom, String description) {
        // "this." sert a distinguer l'attribut de la classe du parametre qui porte le meme nom
        this.nom = nom;
        this.description = description;
    }

    // Getter pour lire le nom depuis d'autres classes (comme Monstre ou Joueur) alors qu'il est private
    public String getNom() {
        return nom;
    }

    // Setter pour modifier le nom si besoin sans toucher directement a l'attribut
    public void setNom(String nom) {
        this.nom = nom;
    }

    // Getter pour recuperer la description de la carte
    public String getDescription() {
        return description;
    }

    // Setter pour mettre a jour la description si besoin
    public void setDescription(String description) {
        this.description = description;
    }
}
